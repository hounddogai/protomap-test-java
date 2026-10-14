package com.acme.finance.fpna.driver.agreement;

import java.util.ArrayList;
import java.util.List;

public record DriverMappingRequiredExternalRefRule(String message) implements DriverMappingRule {
    @Override
    public List<String> check(DriverMapping item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
