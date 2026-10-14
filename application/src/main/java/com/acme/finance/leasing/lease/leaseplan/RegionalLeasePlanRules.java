package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.List;

public final class RegionalLeasePlanRules {
    private RegionalLeasePlanRules() {}

    public static RegionalLeasePlanValidator defaultRegionalLeasePlanValidator() {
        return new RegionalLeasePlanValidator(
                new ArrayList<>(List.of(
                        new RegionalLeasePlanRevisionRangeRule(255, 3600),
                        new RegionalLeasePlanRequiredLabelRule("regional lease plan needs an entry"),
                        new RegionalLeasePlanRateRangeRule(9.6, 3449.0),
                        new RegionalLeasePlanAllowedCodeRule(new ArrayList<>()))));
    }
}
