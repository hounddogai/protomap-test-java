package com.acme.finance.investor.allocation.allocationassignment;

/** How screens and exports show a global allocation entry. */
public record GlobalAllocationEntryView(
        String codeText,
        String name,
        String sourceText,
        String discount,
        String attempts,
        String phoneText,
        String amount,
        String country,
        String durationMinutes,
        String minimum,
        String ceiling,
        String statusLabel) {}
