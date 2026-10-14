package com.acme.finance.revrec.standaloneprice.target;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceMappingRequiredCodeRule(String message) implements StandalonePriceMappingRule {
    @Override
    public List<String> check(StandalonePriceMapping item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
