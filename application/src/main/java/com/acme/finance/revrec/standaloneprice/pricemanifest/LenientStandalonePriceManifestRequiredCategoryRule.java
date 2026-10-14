package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.ArrayList;
import java.util.List;

public record LenientStandalonePriceManifestRequiredCategoryRule(
        String message) implements LenientStandalonePriceManifestRule {
    @Override
    public List<String> check(LenientStandalonePriceManifest item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
