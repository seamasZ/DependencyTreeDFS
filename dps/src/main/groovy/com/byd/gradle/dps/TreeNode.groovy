package com.byd.gradle.dps


class TreeNode {

    DependencyNode node

    Map<String, NodeMeta> flattenedChild
    List<TreeNode> children

    TreeNode() {
        node = new DependencyNode()

        flattenedChild = new HashMap<>()
        children = new LinkedList<>()
    }
}
