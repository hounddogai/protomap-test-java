package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnSlotRules {
    private StatutoryReturnSlotRules() {}

    public static StatutoryReturnSlotValidator defaultStatutoryReturnSlotValidator() {
        return new StatutoryReturnSlotValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnSlotCapacityRangeRule(3600, 86400),
                        new StatutoryReturnSlotRequiredChannelRule("statutory return slot needs this field"),
                        new StatutoryReturnSlotRequiredNotesRule("statutory return slot needs this field"),
                        new StatutoryReturnSlotChannelLengthRule(3600),
                        new StatutoryReturnSlotCodeLengthRule(255))));
    }
}
