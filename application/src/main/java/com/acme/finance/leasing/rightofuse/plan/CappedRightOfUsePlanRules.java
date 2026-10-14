package com.acme.finance.leasing.rightofuse.plan;

import java.util.ArrayList;
import java.util.List;

public final class CappedRightOfUsePlanRules {
    private CappedRightOfUsePlanRules() {}

    public static CappedRightOfUsePlanValidator defaultCappedRightOfUsePlanValidator() {
        return new CappedRightOfUsePlanValidator(
                new ArrayList<>(List.of(
                        new CappedRightOfUsePlanQuantityRangeRule(64, 120),
                        new CappedRightOfUsePlanDiscountRangeRule(7.0, 1287.4),
                        new CappedRightOfUsePlanActiveGuardRule(3600),
                        new CappedRightOfUsePlanCodeLengthRule(120),
                        new CappedRightOfUsePlanRateRangeRule(2.6, 885.2),
                        new CappedRightOfUsePlanRequiredLabelRule("capped right of use plan needs an entry"))));
    }
}
