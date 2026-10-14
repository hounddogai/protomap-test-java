package com.acme.finance.revrec.deferral.slot;

import java.util.ArrayList;
import java.util.List;

public final class DeferralSlotRules {
    private DeferralSlotRules() {}

    public static DeferralSlotValidator defaultDeferralSlotValidator() {
        return new DeferralSlotValidator(
                new ArrayList<>(List.of(
                        new DeferralSlotRequiredSegmentRule("deferral slot needs a value"),
                        new DeferralSlotCodeLengthRule(86400),
                        new DeferralSlotRequiredCodeRule("deferral slot needs a value"))));
    }
}
