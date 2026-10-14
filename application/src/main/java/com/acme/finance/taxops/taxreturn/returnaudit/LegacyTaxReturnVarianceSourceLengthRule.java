package com.acme.finance.taxops.taxreturn.returnaudit;

import java.util.ArrayList;
import java.util.List;

public record LegacyTaxReturnVarianceSourceLengthRule(int maxLength) implements LegacyTaxReturnVarianceRule {
    @Override
    public List<String> check(LegacyTaxReturnVariance item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
