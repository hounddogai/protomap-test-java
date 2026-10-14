package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.List;

public record PendingStandalonePriceTierRequiredCategoryRule(String message) implements PendingStandalonePriceTierRule {
    @Override
    public List<String> check(PendingStandalonePriceTier item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
