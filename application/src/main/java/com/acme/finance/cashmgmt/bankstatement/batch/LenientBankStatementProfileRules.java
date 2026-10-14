package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;
import java.util.List;

public final class LenientBankStatementProfileRules {
    private LenientBankStatementProfileRules() {}

    public static LenientBankStatementProfileValidator defaultLenientBankStatementProfileValidator() {
        return new LenientBankStatementProfileValidator(
                new ArrayList<>(List.of(
                        new LenientBankStatementProfileGlAccountLengthRule(86400),
                        new LenientBankStatementProfileVisibleGuardRule(0.7),
                        new LenientBankStatementProfileRatioRangeRule(10.0, 2986.7),
                        new LenientBankStatementProfileCostRangeRule(1.6, 2927.7),
                        new LenientBankStatementProfileAllowedGlAccountRule(
                                new ArrayList<>(List.of("global", "fallback", "primary"))))));
    }
}
