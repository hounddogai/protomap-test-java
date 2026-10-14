package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveStandalonePriceQuotaRequiredNameRule(String message) implements AdaptiveStandalonePriceQuotaRule {
    @Override
    public List<String> check(AdaptiveStandalonePriceQuota item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
