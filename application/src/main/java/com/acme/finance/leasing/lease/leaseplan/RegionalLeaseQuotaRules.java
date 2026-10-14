package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.List;

public final class RegionalLeaseQuotaRules {
    private RegionalLeaseQuotaRules() {}

    public static RegionalLeaseQuotaValidator defaultRegionalLeaseQuotaValidator() {
        return new RegionalLeaseQuotaValidator(
                new ArrayList<>(List.of(
                        new RegionalLeaseQuotaRequiredLabelRule("regional lease quota needs a value"),
                        new RegionalLeaseQuotaQuantityRangeRule(64, 1000),
                        new RegionalLeaseQuotaAllowedCurrencyRule(new ArrayList<>(List.of("scheduled", "pending"))))));
    }
}
