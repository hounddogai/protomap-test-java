package com.acme.finance.revrec.standaloneprice.pricemanifest;

/** How screens and exports show a lenient standalone price slot. */
public record LenientStandalonePriceSlotView(
        String code,
        String label,
        String fiscalPeriod,
        String maximum,
        String score,
        String interestRate,
        String contactEmail,
        String discount,
        String durationMinutes,
        String region,
        String statusLabel) {}
