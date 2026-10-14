package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveStandalonePriceQuotaRequiredSourceRule(
        String message) implements AdaptiveStandalonePriceQuotaRule {
    @Override
    public List<String> check(AdaptiveStandalonePriceQuota item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
