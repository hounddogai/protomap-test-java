package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveStandalonePriceBundleRequiredLabelRule(
        String message) implements AdaptiveStandalonePriceBundleRule {
    @Override
    public List<String> check(AdaptiveStandalonePriceBundle item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
