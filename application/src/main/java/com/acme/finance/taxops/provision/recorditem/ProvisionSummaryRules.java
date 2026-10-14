package com.acme.finance.taxops.provision.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionSummaryRules {
    private ProvisionSummaryRules() {}

    public static ProvisionSummaryValidator defaultProvisionSummaryValidator() {
        return new ProvisionSummaryValidator(
                new ArrayList<>(List.of(
                        new ProvisionSummaryCostCenterLengthRule(255),
                        new ProvisionSummaryRequiredCodeRule("provision summary needs an entry"),
                        new ProvisionSummaryRequiredCostCenterRule("provision summary needs a value"),
                        new ProvisionSummaryPinnedGuardRule(4.0))));
    }
}
