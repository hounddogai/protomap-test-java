package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceWindowRequiredCodeRule(String message) implements StandalonePriceWindowRule {
    @Override
    public List<String> check(StandalonePriceWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
