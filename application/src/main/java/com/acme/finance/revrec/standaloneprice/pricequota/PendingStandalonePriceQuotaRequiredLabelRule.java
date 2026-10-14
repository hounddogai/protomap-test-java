package com.acme.finance.revrec.standaloneprice.pricequota;

import java.util.ArrayList;
import java.util.List;

public record PendingStandalonePriceQuotaRequiredLabelRule(String message) implements PendingStandalonePriceQuotaRule {
    @Override
    public List<String> check(PendingStandalonePriceQuota item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
