package com.acme.finance.taxops.taxlot.audit;

/** How screens and exports show a batched tax lot metric. */
public record BatchedTaxLotMetricView(
        String code,
        String label,
        String sequence,
        String archived,
        String phone,
        String exposureText,
        String currency,
        String contactEmail,
        String countryText,
        String durationMinutes,
        String statusLabel) {}
