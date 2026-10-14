package com.acme.finance.regreport.statutoryreturn.template;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnCycleRules {
    private StatutoryReturnCycleRules() {}

    public static StatutoryReturnCycleValidator defaultStatutoryReturnCycleValidator() {
        return new StatutoryReturnCycleValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnCycleAllowedCostCenterRule(
                                new ArrayList<>(List.of("adaptive", "pending", "scheduled"))),
                        new StatutoryReturnCycleMaximumRangeRule(5.7, 751.2),
                        new StatutoryReturnCycleNameLengthRule(32))));
    }
}
