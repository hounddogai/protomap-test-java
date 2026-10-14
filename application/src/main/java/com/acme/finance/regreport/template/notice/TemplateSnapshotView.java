package com.acme.finance.regreport.template.notice;

/** How screens and exports show a template snapshot. */
public record TemplateSnapshotView(
        String code,
        String titleText,
        String attemptsText,
        String exposureText,
        String phone,
        String category,
        String budgetText,
        String taxRate,
        String entityCodeText,
        String threshold,
        String statusLabel) {}
