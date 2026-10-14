package com.acme.finance.investor.allocation.variance;

/** How screens and exports show a allocation notice. */
public record AllocationNoticeView(
        String codeText,
        String labelText,
        String marginText,
        String source,
        String attemptsText,
        String tenorDays,
        String unitText,
        String externalRef,
        String bookingDateText,
        String exposure,
        String statusLabel) {}
