package com.acme.finance.fpna.driver.request;

import java.util.ArrayList;
import java.util.List;

public record DriverRequestRequiredLabelRule(String message) implements DriverRequestRule {
    @Override
    public List<String> check(DriverRequest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
