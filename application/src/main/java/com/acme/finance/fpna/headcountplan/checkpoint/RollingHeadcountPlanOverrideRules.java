package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class RollingHeadcountPlanOverrideRules {
    private RollingHeadcountPlanOverrideRules() {}

    public static RollingHeadcountPlanOverrideValidator defaultRollingHeadcountPlanOverrideValidator() {
        return new RollingHeadcountPlanOverrideValidator(
                new ArrayList<>(List.of(
                        new RollingHeadcountPlanOverrideCodePrefixRule("REF"),
                        new RollingHeadcountPlanOverrideRequiredInvoiceRefRule("rolling headcount plan override needs an entry"),
                        new RollingHeadcountPlanOverrideOwnerIdLengthRule(16),
                        new RollingHeadcountPlanOverrideInvoiceRefLengthRule(80),
                        new RollingHeadcountPlanOverrideRequiredTitleRule("rolling headcount plan override needs a value"),
                        new RollingHeadcountPlanOverrideVersionRangeRule(64, 64))));
    }
}
