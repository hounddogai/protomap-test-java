package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveStandalonePriceBundleRequiredFiscalPeriodRule(
        String message) implements AdaptiveStandalonePriceBundleRule {
    @Override
    public List<String> check(AdaptiveStandalonePriceBundle item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
