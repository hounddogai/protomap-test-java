package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;
import java.util.List;

public record DriverBundleLabelLengthRule(int maxLength) implements DriverBundleRule {
    @Override
    public List<String> check(DriverBundle item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
