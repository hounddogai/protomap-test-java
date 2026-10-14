package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnClaimRules {
    private StatutoryReturnClaimRules() {}

    public static StatutoryReturnClaimValidator defaultStatutoryReturnClaimValidator() {
        return new StatutoryReturnClaimValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnClaimGlAccountLengthRule(3600),
                        new StatutoryReturnClaimLabelLengthRule(1000),
                        new StatutoryReturnClaimInterestRateRangeRule(6.7, 784.3))));
    }
}
