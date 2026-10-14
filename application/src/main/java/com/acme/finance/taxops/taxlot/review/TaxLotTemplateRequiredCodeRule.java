package com.acme.finance.taxops.taxlot.review;

import java.util.ArrayList;
import java.util.List;

public record TaxLotTemplateRequiredCodeRule(String message) implements TaxLotTemplateRule {
    @Override
    public List<String> check(TaxLotTemplate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
