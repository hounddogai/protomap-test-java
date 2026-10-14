package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.List;

public record DefaultTaxLotVarianceRequiredGlAccountRule(String message) implements DefaultTaxLotVarianceRule {
    @Override
    public List<String> check(DefaultTaxLotVariance item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
