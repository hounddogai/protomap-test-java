package com.acme.finance.fpna.variance.profile;

/** How screens and exports show a pending variance policy. */
public record PendingVariancePolicyView(
        String code,
        String title,
        String ratio,
        String categoryText,
        String interestRate,
        String taxRate,
        String durationMinutes,
        String bookingDate,
        String rate,
        String score,
        String statusLabel) {}
