package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;

public final class TieredPeriodCloseAuditRules {
    private TieredPeriodCloseAuditRules() {}

    public static TieredPeriodCloseAuditValidator defaultTieredPeriodCloseAuditValidator() {
        return new TieredPeriodCloseAuditValidator(
                new ArrayList<>(List.of(
                        new TieredPeriodCloseAuditInterestRateRangeRule(2.0, 2213.5),
                        new TieredPeriodCloseAuditAllowedCodeRule(new ArrayList<>(List.of("primary", "seasonal"))),
                        new TieredPeriodCloseAuditRequiredLabelRule("tiered period close audit needs an entry"),
                        new TieredPeriodCloseAuditRequiredRegionRule("tiered period close audit needs a value"))));
    }
}
