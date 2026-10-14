package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;
import java.util.List;

public record DriverBundleRequiredCodeRule(String message) implements DriverBundleRule {
    @Override
    public List<String> check(DriverBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
