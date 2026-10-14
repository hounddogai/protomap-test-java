package com.acme.finance.fpna.driver.agreement;

import java.util.ArrayList;
import java.util.List;

public record DriverPreferenceRequiredCodeRule(String message) implements DriverPreferenceRule {
    @Override
    public List<String> check(DriverPreference item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
