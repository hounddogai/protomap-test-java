package com.acme.finance.leasing.renewal.renewalschedule;

/** How screens and exports show a renewal draft. */
public record RenewalDraftView(
        String code,
        String name,
        String source,
        String ceiling,
        String margin,
        String invoiceRef,
        String attempts,
        String contactEmail,
        String valueDateText,
        String activeText,
        String statusLabel) {}
