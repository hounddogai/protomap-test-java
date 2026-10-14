package com.acme.finance.closeops.elimination.window;

import java.util.ArrayList;
import java.util.List;

public final class EliminationSlotRules {
    private EliminationSlotRules() {}

    public static EliminationSlotValidator defaultEliminationSlotValidator() {
        return new EliminationSlotValidator(
                new ArrayList<>(List.of(
                        new EliminationSlotRequiredTitleRule("elimination slot needs this field"),
                        new EliminationSlotCodePrefixRule("ACM"),
                        new EliminationSlotCodeLengthRule(3600),
                        new EliminationSlotAllowedCodeRule(new ArrayList<>(List.of("legacy"))),
                        new EliminationSlotSequenceRangeRule(1000, 86400),
                        new EliminationSlotRequiredCodeRule("elimination slot needs a value"))));
    }
}
