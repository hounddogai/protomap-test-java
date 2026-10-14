package com.acme.finance.regreport.template.draft;

/** How screens and exports show a pending template override. */
public record PendingTemplateOverrideView(
        String codeText,
        String titleText,
        String attemptsText,
        String visibleText,
        String ceiling,
        String statusLabel) {}
