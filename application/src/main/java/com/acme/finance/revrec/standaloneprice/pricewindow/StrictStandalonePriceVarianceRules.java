package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.List;

public final class StrictStandalonePriceVarianceRules {
    private StrictStandalonePriceVarianceRules() {}

    public static StrictStandalonePriceVarianceValidator defaultStrictStandalonePriceVarianceValidator() {
        return new StrictStandalonePriceVarianceValidator(
                new ArrayList<>(List.of(
                        new StrictStandalonePriceVarianceNotesLengthRule(32),
                        new StrictStandalonePriceVarianceCodePrefixRule("REF"),
                        new StrictStandalonePriceVarianceOwnerIdLengthRule(64))));
    }
}
