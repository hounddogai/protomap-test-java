package com.acme.finance.fpna.variance.variancebundle;

/** How screens and exports show a pending variance cycle. */
public record PendingVarianceCycleView(
        String code,
        String title,
        String phone,
        String minimum,
        String taxRateText,
        String endsAt,
        String statusLabel) {}
