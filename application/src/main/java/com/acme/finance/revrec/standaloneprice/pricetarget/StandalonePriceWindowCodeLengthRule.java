package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceWindowCodeLengthRule(int maxLength) implements StandalonePriceWindowRule {
    @Override
    public List<String> check(StandalonePriceWindow item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
