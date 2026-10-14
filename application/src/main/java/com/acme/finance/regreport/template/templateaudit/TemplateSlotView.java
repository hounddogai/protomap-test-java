package com.acme.finance.regreport.template.templateaudit;

/** How screens and exports show a template slot. */
public record TemplateSlotView(
        String code,
        String title,
        String updatedAtText,
        String nameText,
        String invoiceRef,
        String statusLabel) {}
