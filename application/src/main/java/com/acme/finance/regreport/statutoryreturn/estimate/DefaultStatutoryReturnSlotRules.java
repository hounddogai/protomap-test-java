package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.ArrayList;
import java.util.List;

public final class DefaultStatutoryReturnSlotRules {
    private DefaultStatutoryReturnSlotRules() {}

    public static DefaultStatutoryReturnSlotValidator defaultDefaultStatutoryReturnSlotValidator() {
        return new DefaultStatutoryReturnSlotValidator(
                new ArrayList<>(List.of(
                        new DefaultStatutoryReturnSlotApprovalLimitRangeRule(5.7, 3027.8),
                        new DefaultStatutoryReturnSlotAllowedLabelRule(new ArrayList<>(List.of("batched", "regional"))),
                        new DefaultStatutoryReturnSlotUpdatedAtRangeRule(80, 255),
                        new DefaultStatutoryReturnSlotCodeLengthRule(64))));
    }
}
