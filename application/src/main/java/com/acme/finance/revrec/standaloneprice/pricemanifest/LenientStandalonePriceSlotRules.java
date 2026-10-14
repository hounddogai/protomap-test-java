package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.ArrayList;
import java.util.List;

public final class LenientStandalonePriceSlotRules {
    private LenientStandalonePriceSlotRules() {}

    public static LenientStandalonePriceSlotValidator defaultLenientStandalonePriceSlotValidator() {
        return new LenientStandalonePriceSlotValidator(
                new ArrayList<>(List.of(
                        new LenientStandalonePriceSlotDiscountRangeRule(6.2, 2023.9),
                        new LenientStandalonePriceSlotCodePrefixRule("ACM"),
                        new LenientStandalonePriceSlotFiscalPeriodLengthRule(16))));
    }
}
