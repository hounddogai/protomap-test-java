package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;

public record GlobalStandalonePriceSlotCodeLengthRule(int maxLength) implements GlobalStandalonePriceSlotRule {
    @Override
    public List<String> check(GlobalStandalonePriceSlot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
