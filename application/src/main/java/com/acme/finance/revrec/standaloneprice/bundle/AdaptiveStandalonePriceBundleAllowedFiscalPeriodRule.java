package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveStandalonePriceBundleAllowedFiscalPeriodRule(
        List<String> allowed) implements AdaptiveStandalonePriceBundleRule {
    @Override
    public List<String> check(AdaptiveStandalonePriceBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getFiscalPeriod()))) {
            return new ArrayList<>(List.of(String.format("fiscal period %s is expired", item.getFiscalPeriod())));
        }
        return new ArrayList<>();
    }
}
