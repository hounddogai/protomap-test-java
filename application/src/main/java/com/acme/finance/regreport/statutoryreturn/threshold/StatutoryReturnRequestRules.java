package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnRequestRules {
    private StatutoryReturnRequestRules() {}

    public static StatutoryReturnRequestValidator defaultStatutoryReturnRequestValidator() {
        return new StatutoryReturnRequestValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnRequestWindowDaysRangeRule(3600, 3600),
                        new StatutoryReturnRequestRequiredCodeRule("statutory return request needs an entry"),
                        new StatutoryReturnRequestAllowedCodeRule(new ArrayList<>()),
                        new StatutoryReturnRequestCodeLengthRule(120),
                        new StatutoryReturnRequestCodePrefixRule("REF"))));
    }
}
