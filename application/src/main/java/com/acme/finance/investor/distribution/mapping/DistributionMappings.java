package com.acme.finance.investor.distribution.mapping;

public final class DistributionMappings {
    private DistributionMappings() {}

    /** Starts a distribution mapping in status new. */
    public static DistributionMapping newDistributionMapping(String code, String title) {
        return new DistributionMapping(code, title, 0, 0, 0.0, "", "", DistributionMappingStatus.NEW);
    }
}
