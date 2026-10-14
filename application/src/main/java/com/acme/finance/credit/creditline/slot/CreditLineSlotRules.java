package com.acme.finance.credit.creditline.slot;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineSlotRules {
    private CreditLineSlotRules() {}

    public static CreditLineSlotValidator defaultCreditLineSlotValidator() {
        return new CreditLineSlotValidator(
                new ArrayList<>(List.of(
                        new CreditLineSlotChannelLengthRule(255),
                        new CreditLineSlotAllowedTitleRule(new ArrayList<>(List.of("pending", "weighted"))),
                        new CreditLineSlotVisibleGuardRule(5.0))));
    }
}
