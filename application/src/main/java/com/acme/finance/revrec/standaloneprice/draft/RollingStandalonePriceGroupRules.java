package com.acme.finance.revrec.standaloneprice.draft;

import java.util.ArrayList;
import java.util.List;

public final class RollingStandalonePriceGroupRules {
    private RollingStandalonePriceGroupRules() {}

    public static RollingStandalonePriceGroupValidator defaultRollingStandalonePriceGroupValidator() {
        return new RollingStandalonePriceGroupValidator(
                new ArrayList<>(List.of(
                        new RollingStandalonePriceGroupCeilingRangeRule(0.3, 1247.5),
                        new RollingStandalonePriceGroupOwnerIdLengthRule(120),
                        new RollingStandalonePriceGroupCodePrefixRule("ACM"),
                        new RollingStandalonePriceGroupValueDateRangeRule(16, 3600),
                        new RollingStandalonePriceGroupVisibleGuardRule(16))));
    }
}
