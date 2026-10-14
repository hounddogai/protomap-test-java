package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public final class GlobalAccrualSlotRules {
    private GlobalAccrualSlotRules() {}

    public static GlobalAccrualSlotValidator defaultGlobalAccrualSlotValidator() {
        return new GlobalAccrualSlotValidator(
                new ArrayList<>(List.of(
                        new GlobalAccrualSlotTitleLengthRule(1000),
                        new GlobalAccrualSlotRequiredCodeRule("global accrual slot needs an entry"),
                        new GlobalAccrualSlotCodeLengthRule(86400),
                        new GlobalAccrualSlotRequiredTitleRule("global accrual slot needs an entry"),
                        new GlobalAccrualSlotChannelLengthRule(32),
                        new GlobalAccrualSlotRequiredChannelRule("global accrual slot needs an entry"))));
    }
}
