package com.acme.finance.spendctl.purchasecard.score;

import java.util.ArrayList;
import java.util.List;

public record LegacyPurchaseCardSlotRequiredCountryRule(String message) implements LegacyPurchaseCardSlotRule {
    @Override
    public List<String> check(LegacyPurchaseCardSlot item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
