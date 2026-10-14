package com.acme.finance.revrec.contract.segment;

/** How screens and exports show a lenient contract segment. */
public record LenientContractSegmentView(
        String code,
        String title,
        String pinned,
        String weightText,
        String invoiceRef,
        String valueDate,
        String limit,
        String statusLabel) {}
