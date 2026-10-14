package com.acme.finance.fpna.driver.claim;

import java.util.ArrayList;
import java.util.List;

public record SeasonalDriverVarianceCodeLengthRule(int maxLength) implements SeasonalDriverVarianceRule {
    @Override
    public List<String> check(SeasonalDriverVariance item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
