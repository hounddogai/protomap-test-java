package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;

public record GlobalStandalonePriceSlotPhoneLengthRule(int maxLength) implements GlobalStandalonePriceSlotRule {
    @Override
    public List<String> check(GlobalStandalonePriceSlot item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
