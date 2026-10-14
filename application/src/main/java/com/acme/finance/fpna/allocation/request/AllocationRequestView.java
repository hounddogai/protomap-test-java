package com.acme.finance.fpna.allocation.request;

/** How screens and exports show a allocation request. */
public record AllocationRequestView(
        String code,
        String titleText,
        String invoiceRef,
        String createdAt,
        String taxRateText,
        String floorValue,
        String score,
        String sequence,
        String statusLabel) {}
