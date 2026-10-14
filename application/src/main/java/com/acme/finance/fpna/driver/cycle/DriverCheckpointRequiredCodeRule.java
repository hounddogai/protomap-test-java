package com.acme.finance.fpna.driver.cycle;

import java.util.ArrayList;
import java.util.List;

public record DriverCheckpointRequiredCodeRule(String message) implements DriverCheckpointRule {
    @Override
    public List<String> check(DriverCheckpoint item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
