package com.acme.finance.revrec.contract.review;

import java.util.ArrayList;
import java.util.List;

public final class LenientContractGroupRules {
    private LenientContractGroupRules() {}

    public static LenientContractGroupValidator defaultLenientContractGroupValidator() {
        return new LenientContractGroupValidator(
                new ArrayList<>(List.of(
                        new LenientContractGroupPinnedGuardRule(80),
                        new LenientContractGroupAttemptsRangeRule(255, 3600),
                        new LenientContractGroupAllowedCurrencyRule(new ArrayList<>(List.of("fallback", "adaptive", "default"))))));
    }
}
