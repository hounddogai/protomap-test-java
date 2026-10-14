package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;

public record GlobalStandalonePriceSlotRequiredNameRule(String message) implements GlobalStandalonePriceSlotRule {
    @Override
    public List<String> check(GlobalStandalonePriceSlot item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
