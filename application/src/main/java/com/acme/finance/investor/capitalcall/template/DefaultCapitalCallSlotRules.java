package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.List;

public final class DefaultCapitalCallSlotRules {
    private DefaultCapitalCallSlotRules() {}

    public static DefaultCapitalCallSlotValidatorExtra defaultDefaultCapitalCallSlotValidator() {
        return new DefaultCapitalCallSlotValidatorExtra(
                new ArrayList<>(List.of(
                        new DefaultCapitalCallSlotRevisionRangeRule(64, 80),
                        new DefaultCapitalCallSlotRequiredTitleRule("default capital call slot needs an entry"),
                        new DefaultCapitalCallSlotTitleLengthRule(120),
                        new DefaultCapitalCallSlotRequiredCodeRule("default capital call slot needs this field"),
                        new DefaultCapitalCallSlotUpdatedAtRangeRule(32, 255))));
    }
}
