package com.acme.finance.leasing.renewal.group;

import java.util.ArrayList;
import java.util.List;

public final class TieredRenewalGroupRules {
    private TieredRenewalGroupRules() {}

    public static TieredRenewalGroupValidator defaultTieredRenewalGroupValidator() {
        return new TieredRenewalGroupValidator(
                new ArrayList<>(List.of(
                        new TieredRenewalGroupChecksumLengthRule(32),
                        new TieredRenewalGroupTitleLengthRule(3600),
                        new TieredRenewalGroupRequiredCodeRule("tiered renewal group needs this field"),
                        new TieredRenewalGroupUpdatedAtRangeRule(64, 1000),
                        new TieredRenewalGroupRequiredChecksumRule("tiered renewal group needs a value"),
                        new TieredRenewalGroupAllowedCostCenterRule(new ArrayList<>(List.of("strict", "global"))))));
    }
}
