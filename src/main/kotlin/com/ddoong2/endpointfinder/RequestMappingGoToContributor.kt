package com.ddoong2.endpointfinder

import com.ddoong2.endpointfinder.extensions.Extensions
import com.intellij.ide.actions.searcheverywhere.AbstractGotoSEContributor
import com.intellij.ide.actions.searcheverywhere.SearchEverywhereContributor
import com.intellij.ide.actions.searcheverywhere.SearchEverywhereContributorFactory
import com.intellij.ide.util.gotoByName.FilteringGotoByModel
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.project.Project

class RequestMappingGoToContributor(event: AnActionEvent) : AbstractGotoSEContributor(event) {

    override fun createModel(project: Project): FilteringGotoByModel<*> = RequestMappingModel(project, Extensions.getExtensions())

    override fun getSortWeight(): Int = 1000

    override fun getGroupName(): String = "Request mapping"

    override fun showInFindResults(): Boolean = false

    class Factory : SearchEverywhereContributorFactory<Any> {
        override fun createContributor(initEvent: AnActionEvent): SearchEverywhereContributor<Any> =
            RequestMappingGoToContributor(initEvent)
    }
}
