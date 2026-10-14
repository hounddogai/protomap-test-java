package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;
import java.util.List;

public record BatchedDriverCycleRequiredGlAccountRule(String message) implements BatchedDriverCycleRule {
    @Override
    public List<String> check(BatchedDriverCycle item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
