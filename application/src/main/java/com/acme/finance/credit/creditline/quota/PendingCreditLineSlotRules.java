package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.List;

public final class PendingCreditLineSlotRules {
    private PendingCreditLineSlotRules() {}

    public static PendingCreditLineSlotValidator defaultPendingCreditLineSlotValidator() {
        return new PendingCreditLineSlotValidator(
                new ArrayList<>(List.of(
                        new PendingCreditLineSlotCodeLengthRule(120),
                        new PendingCreditLineSlotBatchSizeRangeRule(80, 1000),
                        new PendingCreditLineSlotRequiredTitleRule("pending credit line slot needs a value"),
                        new PendingCreditLineSlotAllowedTitleRule(new ArrayList<>(List.of("scheduled", "scheduled"))),
                        new PendingCreditLineSlotDescriptionLengthRule(255))));
    }
}
