package com.acme.finance.revrec.performanceobligation.mapping;

public final class DefaultPerformanceObligationMappings {
    private DefaultPerformanceObligationMappings() {}

    /** Starts a default performance obligation mapping in status new. */
    public static DefaultPerformanceObligationMapping newDefaultPerformanceObligationMapping(String code, String label) {
        return new DefaultPerformanceObligationMapping(
                code,
                label,
                "",
                "",
                0,
                0,
                "",
                DefaultPerformanceObligationMappingStatus.NEW);
    }
}
