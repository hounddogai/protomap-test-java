package com.acme.finance.taxops.taxlot.variance;

import java.util.ArrayList;
import java.util.List;

public record TaxLotVarianceRequiredLabelRule(String message) implements TaxLotVarianceRule {
    @Override
    public List<String> check(TaxLotVariance item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
