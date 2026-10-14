package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveStandalonePriceQuotaAllowedInvoiceRefRule(
        List<String> allowed) implements AdaptiveStandalonePriceQuotaRule {
    @Override
    public List<String> check(AdaptiveStandalonePriceQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is duplicated", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
