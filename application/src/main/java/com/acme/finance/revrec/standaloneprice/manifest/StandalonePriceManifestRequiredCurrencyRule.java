package com.acme.finance.revrec.standaloneprice.manifest;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceManifestRequiredCurrencyRule(String message) implements StandalonePriceManifestRule {
    @Override
    public List<String> check(StandalonePriceManifest item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
