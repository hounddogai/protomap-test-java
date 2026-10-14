package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnRecordRules {
    private StatutoryReturnRecordRules() {}

    public static StatutoryReturnRecordValidator defaultStatutoryReturnRecordValidator() {
        return new StatutoryReturnRecordValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnRecordRequiredNameRule("statutory return record needs a value"),
                        new StatutoryReturnRecordRequiredSourceRule("statutory return record needs this field"),
                        new StatutoryReturnRecordCodeLengthRule(1000))));
    }
}
