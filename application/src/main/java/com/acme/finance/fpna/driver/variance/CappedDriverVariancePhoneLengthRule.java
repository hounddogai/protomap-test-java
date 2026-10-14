package com.acme.finance.fpna.driver.variance;

import java.util.ArrayList;
import java.util.List;

public record CappedDriverVariancePhoneLengthRule(int maxLength) implements CappedDriverVarianceRule {
    @Override
    public List<String> check(CappedDriverVariance item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
