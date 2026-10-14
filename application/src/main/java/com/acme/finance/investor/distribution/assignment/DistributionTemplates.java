package com.acme.finance.investor.distribution.assignment;

public final class DistributionTemplates {
    private DistributionTemplates() {}

    /** Starts a distribution template in status idle. */
    public static DistributionTemplate newDistributionTemplate(String code, String label) {
        return new DistributionTemplate(
                code,
                label,
                0.0,
                0,
                false,
                "",
                "",
                "",
                "",
                0.0,
                0.0,
                DistributionTemplateStatus.IDLE);
    }
}
