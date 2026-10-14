package com.acme.finance.spendctl.purchasecard.score;

import java.util.ArrayList;
import java.util.List;

public record LegacyPurchaseCardSlotCountryLengthRule(int maxLength) implements LegacyPurchaseCardSlotRule {
    @Override
    public List<String> check(LegacyPurchaseCardSlot item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
