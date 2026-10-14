package com.acme.finance.taxops.withholding.milestone;

public final class RegionalWithholdingRules {
    private RegionalWithholdingRules() {}

    /** Starts a regional withholding rule in status open. */
    public static RegionalWithholdingRule newRegionalWithholdingRule(String code, String name) {
        return new RegionalWithholdingRule(
                code,
                name,
                "",
                0.0,
                0,
                "",
                0,
                0,
                "",
                0.0,
                0.0,
                RegionalWithholdingRuleStatus.OPEN);
    }
}
