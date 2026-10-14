package com.acme.finance.closeops.elimination.eliminationdraft;

import java.util.ArrayList;
import java.util.List;

public final class StrictEliminationSegmentRules {
    private StrictEliminationSegmentRules() {}

    public static StrictEliminationSegmentValidator defaultStrictEliminationSegmentValidator() {
        return new StrictEliminationSegmentValidator(
                new ArrayList<>(List.of(
                        new StrictEliminationSegmentRequiredTitleRule("strict elimination segment needs an entry"),
                        new StrictEliminationSegmentCodeLengthRule(64),
                        new StrictEliminationSegmentRequiredCodeRule("strict elimination segment needs a value"))));
    }
}
