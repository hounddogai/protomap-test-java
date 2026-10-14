package com.acme.finance.taxops.taxlot.review;

import java.util.ArrayList;
import java.util.List;

public record TaxLotTemplateNameLengthRule(int maxLength) implements TaxLotTemplateRule {
    @Override
    public List<String> check(TaxLotTemplate item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
