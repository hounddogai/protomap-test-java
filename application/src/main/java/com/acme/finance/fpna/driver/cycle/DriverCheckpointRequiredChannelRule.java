package com.acme.finance.fpna.driver.cycle;

import java.util.ArrayList;
import java.util.List;

public record DriverCheckpointRequiredChannelRule(String message) implements DriverCheckpointRule {
    @Override
    public List<String> check(DriverCheckpoint item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
