package com.acme.finance.taxops.taxlot.variance;

import java.util.ArrayList;
import java.util.List;

public record TaxLotVarianceLabelLengthRule(int maxLength) implements TaxLotVarianceRule {
    @Override
    public List<String> check(TaxLotVariance item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
