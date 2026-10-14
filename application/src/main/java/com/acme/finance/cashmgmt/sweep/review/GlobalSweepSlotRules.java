package com.acme.finance.cashmgmt.sweep.review;

import java.util.ArrayList;
import java.util.List;

public final class GlobalSweepSlotRules {
    private GlobalSweepSlotRules() {}

    public static GlobalSweepSlotValidator defaultGlobalSweepSlotValidator() {
        return new GlobalSweepSlotValidator(
                new ArrayList<>(List.of(
                        new GlobalSweepSlotRequiredNameRule("global sweep slot needs this field"),
                        new GlobalSweepSlotScoreRangeRule(6.1, 735.6),
                        new GlobalSweepSlotRequiredCodeRule("global sweep slot needs a value"),
                        new GlobalSweepSlotCurrencyLengthRule(80),
                        new GlobalSweepSlotExternalRefLengthRule(64))));
    }
}
