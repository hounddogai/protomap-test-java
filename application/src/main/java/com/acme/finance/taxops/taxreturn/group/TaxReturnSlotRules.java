package com.acme.finance.taxops.taxreturn.group;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnSlotRules {
    private TaxReturnSlotRules() {}

    public static TaxReturnSlotValidator defaultTaxReturnSlotValidator() {
        return new TaxReturnSlotValidator(
                new ArrayList<>(List.of(
                        new TaxReturnSlotRequiredSummaryRule("tax return slot needs an entry"),
                        new TaxReturnSlotCodePrefixRule("X"),
                        new TaxReturnSlotRequiredTitleRule("tax return slot needs a value"))));
    }
}
