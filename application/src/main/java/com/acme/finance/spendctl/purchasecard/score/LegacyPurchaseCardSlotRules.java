package com.acme.finance.spendctl.purchasecard.score;

import java.util.ArrayList;
import java.util.List;

public final class LegacyPurchaseCardSlotRules {
    private LegacyPurchaseCardSlotRules() {}

    public static LegacyPurchaseCardSlotValidator defaultLegacyPurchaseCardSlotValidator() {
        return new LegacyPurchaseCardSlotValidator(
                new ArrayList<>(List.of(
                        new LegacyPurchaseCardSlotRequiredLabelRule("legacy purchase card slot needs a value"),
                        new LegacyPurchaseCardSlotRequiredCountryRule("legacy purchase card slot needs an entry"),
                        new LegacyPurchaseCardSlotCountryLengthRule(64),
                        new LegacyPurchaseCardSlotLabelLengthRule(255),
                        new LegacyPurchaseCardSlotRequiredCodeRule("legacy purchase card slot needs a value"))));
    }
}
