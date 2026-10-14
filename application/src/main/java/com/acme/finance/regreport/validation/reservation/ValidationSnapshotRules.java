package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;
import java.util.List;

public final class ValidationSnapshotRules {
    private ValidationSnapshotRules() {}

    public static ValidationSnapshotValidator defaultValidationSnapshotValidator() {
        return new ValidationSnapshotValidator(
                new ArrayList<>(List.of(
                        new ValidationSnapshotAllowedCodeRule(new ArrayList<>(List.of("rolling", "global"))),
                        new ValidationSnapshotTagsLimitRule(32, new ArrayList<>(List.of("manual", "weighted", "strict"))),
                        new ValidationSnapshotCodePrefixRule("REF"),
                        new ValidationSnapshotRequiredNotesRule("validation snapshot needs an entry"),
                        new ValidationSnapshotNotesLengthRule(80),
                        new ValidationSnapshotRequiredTitleRule("validation snapshot needs an entry"))));
    }
}
