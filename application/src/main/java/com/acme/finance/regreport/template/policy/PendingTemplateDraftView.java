package com.acme.finance.regreport.template.policy;

/** How screens and exports show a pending template draft. */
public record PendingTemplateDraftView(
        String code,
        String title,
        String channel,
        String summary,
        String description,
        String costText,
        String statusLabel) {}
