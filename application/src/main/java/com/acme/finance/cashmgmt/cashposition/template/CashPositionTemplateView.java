package com.acme.finance.cashmgmt.cashposition.template;

/** How screens and exports show a cash position template. */
public record CashPositionTemplateView(
        String code,
        String title,
        String summaryText,
        String invoiceRef,
        String pinned,
        String priority,
        String statusLabel) {}
