package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public final class CappedTaxReturnSlotRules {
    private CappedTaxReturnSlotRules() {}

    public static CappedTaxReturnSlotValidator defaultCappedTaxReturnSlotValidator() {
        return new CappedTaxReturnSlotValidator(
                new ArrayList<>(List.of(
                        new CappedTaxReturnSlotRequiredNameRule("capped tax return slot needs a value"),
                        new CappedTaxReturnSlotAllowedLedgerCodeRule(new ArrayList<>()),
                        new CappedTaxReturnSlotCodeLengthRule(120),
                        new CappedTaxReturnSlotRateRangeRule(5.9, 4470.2),
                        new CappedTaxReturnSlotMaximumRangeRule(6.3, 3835.8))));
    }
}
