package com.acme.finance.regreport.validation.budget;

import java.util.ArrayList;
import java.util.List;

public final class ManualValidationSlotRules {
    private ManualValidationSlotRules() {}

    public static ManualValidationSlotValidator defaultManualValidationSlotValidator() {
        return new ManualValidationSlotValidator(
                new ArrayList<>(List.of(
                        new ManualValidationSlotSourceLengthRule(32),
                        new ManualValidationSlotTagsLimitRule(32, new ArrayList<>()),
                        new ManualValidationSlotCodePrefixRule("X"))));
    }
}
