package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveStatutoryReturnDraftRules {
    private AdaptiveStatutoryReturnDraftRules() {}

    public static AdaptiveStatutoryReturnDraftValidator defaultAdaptiveStatutoryReturnDraftValidator() {
        return new AdaptiveStatutoryReturnDraftValidator(
                new ArrayList<>(List.of(
                        new AdaptiveStatutoryReturnDraftRequiredCodeRule("adaptive statutory return draft needs an entry"),
                        new AdaptiveStatutoryReturnDraftPhoneLengthRule(32),
                        new AdaptiveStatutoryReturnDraftLabelLengthRule(120),
                        new AdaptiveStatutoryReturnDraftRequiredLabelRule("adaptive statutory return draft needs this field"))));
    }
}
