package com.acme.finance.revrec.standaloneprice.target;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceMappingRequiredSourceRule(String message) implements StandalonePriceMappingRule {
    @Override
    public List<String> check(StandalonePriceMapping item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
