package com.acme.finance.taxops.taxlot.rollup;

import java.util.ArrayList;
import java.util.List;

public record TaxLotRollupNameLengthRule(int maxLength) implements TaxLotRollupRule {
    @Override
    public List<String> check(TaxLotRollup item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
