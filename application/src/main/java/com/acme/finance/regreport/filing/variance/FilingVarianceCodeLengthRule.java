package com.acme.finance.regreport.filing.variance;

import java.util.ArrayList;
import java.util.List;

public record FilingVarianceCodeLengthRule(int maxLength) implements FilingVarianceRule {
    @Override
    public List<String> check(FilingVariance item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
