package com.acme.finance.taxops.taxlot.exception;

import java.util.ArrayList;
import java.util.List;

public record TaxLotReviewCodeLengthRule(int maxLength) implements TaxLotReviewRule {
    @Override
    public List<String> check(TaxLotReview item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
