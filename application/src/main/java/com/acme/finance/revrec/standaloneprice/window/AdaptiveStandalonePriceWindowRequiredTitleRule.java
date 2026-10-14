package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveStandalonePriceWindowRequiredTitleRule(
        String message) implements AdaptiveStandalonePriceWindowRule {
    @Override
    public List<String> check(AdaptiveStandalonePriceWindow item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
