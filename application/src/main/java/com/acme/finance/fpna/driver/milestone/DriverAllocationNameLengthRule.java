package com.acme.finance.fpna.driver.milestone;

import java.util.ArrayList;
import java.util.List;

public record DriverAllocationNameLengthRule(int maxLength) implements DriverAllocationRule {
    @Override
    public List<String> check(DriverAllocation item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
