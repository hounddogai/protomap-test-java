package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.List;

public record DefaultTaxLotVarianceLocaleLengthRule(int maxLength) implements DefaultTaxLotVarianceRule {
    @Override
    public List<String> check(DefaultTaxLotVariance item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
