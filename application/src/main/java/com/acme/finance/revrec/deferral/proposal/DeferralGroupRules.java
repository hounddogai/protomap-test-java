package com.acme.finance.revrec.deferral.proposal;

import java.util.ArrayList;
import java.util.List;

public final class DeferralGroupRules {
    private DeferralGroupRules() {}

    public static DeferralGroupValidator defaultDeferralGroupValidator() {
        return new DeferralGroupValidator(
                new ArrayList<>(List.of(
                        new DeferralGroupRequiredNameRule("deferral group needs this field"),
                        new DeferralGroupArchivedGuardRule(1000),
                        new DeferralGroupCodeLengthRule(255),
                        new DeferralGroupEntityCodeLengthRule(86400),
                        new DeferralGroupRequiredEntityCodeRule("deferral group needs this field"),
                        new DeferralGroupGraceDaysRangeRule(1000, 1000))));
    }
}
