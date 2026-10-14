package com.acme.finance.regreport.statutoryreturn.draft;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnDraftRules {
    private StatutoryReturnDraftRules() {}

    public static StatutoryReturnDraftValidator defaultStatutoryReturnDraftValidator() {
        return new StatutoryReturnDraftValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnDraftCeilingRangeRule(6.8, 1247.1),
                        new StatutoryReturnDraftLabelLengthRule(255),
                        new StatutoryReturnDraftRequiredCodeRule("statutory return draft needs a value"))));
    }
}
