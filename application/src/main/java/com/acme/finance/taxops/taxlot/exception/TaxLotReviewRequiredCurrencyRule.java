package com.acme.finance.taxops.taxlot.exception;

import java.util.ArrayList;
import java.util.List;

public record TaxLotReviewRequiredCurrencyRule(String message) implements TaxLotReviewRule {
    @Override
    public List<String> check(TaxLotReview item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
