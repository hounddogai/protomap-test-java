package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnDigestRules {
    private StatutoryReturnDigestRules() {}

    public static StatutoryReturnDigestValidator defaultStatutoryReturnDigestValidator() {
        return new StatutoryReturnDigestValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnDigestAttemptsRangeRule(86400, 86400),
                        new StatutoryReturnDigestEndsAtRangeRule(64, 1000),
                        new StatutoryReturnDigestRequiredExternalRefRule("statutory return digest needs this field"),
                        new StatutoryReturnDigestRequiredLabelRule("statutory return digest needs an entry"))));
    }
}
