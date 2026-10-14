package com.acme.finance.revrec.standaloneprice.target;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceMappingCodeLengthRule(int maxLength) implements StandalonePriceMappingRule {
    @Override
    public List<String> check(StandalonePriceMapping item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
