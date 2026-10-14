package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public final class CappedDeferralMilestoneRules {
    private CappedDeferralMilestoneRules() {}

    public static CappedDeferralMilestoneValidator defaultCappedDeferralMilestoneValidator() {
        return new CappedDeferralMilestoneValidator(
                new ArrayList<>(List.of(
                        new CappedDeferralMilestoneRequiredCodeRule("capped deferral milestone needs a value"),
                        new CappedDeferralMilestoneRequiredTitleRule("capped deferral milestone needs an entry"),
                        new CappedDeferralMilestoneRequiredLabelRule("capped deferral milestone needs an entry"))));
    }
}
