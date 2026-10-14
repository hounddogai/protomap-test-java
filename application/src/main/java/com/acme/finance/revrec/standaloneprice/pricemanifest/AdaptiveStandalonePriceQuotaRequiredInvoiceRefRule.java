package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveStandalonePriceQuotaRequiredInvoiceRefRule(
        String message) implements AdaptiveStandalonePriceQuotaRule {
    @Override
    public List<String> check(AdaptiveStandalonePriceQuota item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
