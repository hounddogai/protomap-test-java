package com.acme.finance.fpna.driver.variance;

import java.util.ArrayList;
import java.util.List;

public record CappedDriverVarianceRequiredPhoneRule(String message) implements CappedDriverVarianceRule {
    @Override
    public List<String> check(CappedDriverVariance item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
