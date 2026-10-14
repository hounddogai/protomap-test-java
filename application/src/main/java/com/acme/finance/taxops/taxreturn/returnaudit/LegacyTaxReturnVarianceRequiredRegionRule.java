package com.acme.finance.taxops.taxreturn.returnaudit;

import java.util.ArrayList;
import java.util.List;

public record LegacyTaxReturnVarianceRequiredRegionRule(String message) implements LegacyTaxReturnVarianceRule {
    @Override
    public List<String> check(LegacyTaxReturnVariance item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
