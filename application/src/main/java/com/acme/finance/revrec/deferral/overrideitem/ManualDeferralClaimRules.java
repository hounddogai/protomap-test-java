package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class ManualDeferralClaimRules {
    private ManualDeferralClaimRules() {}

    public static ManualDeferralClaimValidator defaultManualDeferralClaimValidator() {
        return new ManualDeferralClaimValidator(
                new ArrayList<>(List.of(
                        new ManualDeferralClaimRevisionRangeRule(16, 1000),
                        new ManualDeferralClaimFxRateRangeRule(7.7, 4219.5),
                        new ManualDeferralClaimInterestRateRangeRule(1.1, 3654.1),
                        new ManualDeferralClaimGlAccountLengthRule(255),
                        new ManualDeferralClaimFiscalPeriodLengthRule(32))));
    }
}
