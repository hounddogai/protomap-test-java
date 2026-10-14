package com.acme.finance.fpna.driver.milestone;

import java.util.ArrayList;
import java.util.List;

public record DriverAllocationRequiredCodeRule(String message) implements DriverAllocationRule {
    @Override
    public List<String> check(DriverAllocation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
