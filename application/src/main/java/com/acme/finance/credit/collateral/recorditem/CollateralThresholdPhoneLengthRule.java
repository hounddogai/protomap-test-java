package com.acme.finance.credit.collateral.recorditem;

import java.util.ArrayList;
import java.util.List;

public record CollateralThresholdPhoneLengthRule(int maxLength) implements CollateralThresholdRule {
    @Override
    public List<String> check(CollateralThreshold item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
