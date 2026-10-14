package com.acme.finance.revrec.performanceobligation.ledger;

public final class PerformanceObligationMappings {
    private PerformanceObligationMappings() {}

    /** Starts a performance obligation mapping in status created. */
    public static PerformanceObligationMapping newPerformanceObligationMapping(String code, String title) {
        return new PerformanceObligationMapping(
                code,
                title,
                0,
                false,
                "",
                "",
                0,
                0,
                "",
                PerformanceObligationMappingStatus.CREATED);
    }
}
