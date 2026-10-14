package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnCheckpointRules {
    private StatutoryReturnCheckpointRules() {}

    public static StatutoryReturnCheckpointValidator defaultStatutoryReturnCheckpointValidator() {
        return new StatutoryReturnCheckpointValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnCheckpointCodePrefixRule("OPS"),
                        new StatutoryReturnCheckpointRequiredCodeRule("statutory return checkpoint needs a value"),
                        new StatutoryReturnCheckpointCeilingRangeRule(8.4, 2524.8),
                        new StatutoryReturnCheckpointNameLengthRule(64),
                        new StatutoryReturnCheckpointAllowedCodeRule(new ArrayList<>()))));
    }
}
