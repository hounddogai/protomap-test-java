package com.acme.finance.leasing.amortization.rule;

public final class FallbackAmortizationMappings {
    private FallbackAmortizationMappings() {}

    /** Starts a fallback amortization mapping in status proposed. */
    public static FallbackAmortizationMapping newFallbackAmortizationMapping(String code, String label) {
        return new FallbackAmortizationMapping(
                code,
                label,
                0,
                "",
                0,
                false,
                0.0,
                0,
                0,
                0,
                FallbackAmortizationMappingStatus.PROPOSED);
    }
}
