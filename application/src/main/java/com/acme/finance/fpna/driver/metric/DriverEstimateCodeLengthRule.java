package com.acme.finance.fpna.driver.metric;

import java.util.ArrayList;
import java.util.List;

public record DriverEstimateCodeLengthRule(int maxLength) implements DriverEstimateRule {
    @Override
    public List<String> check(DriverEstimate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
