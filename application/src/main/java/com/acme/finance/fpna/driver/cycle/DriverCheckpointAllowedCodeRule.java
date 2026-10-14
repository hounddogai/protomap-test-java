package com.acme.finance.fpna.driver.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DriverCheckpointAllowedCodeRule(List<String> allowed) implements DriverCheckpointRule {
    @Override
    public List<String> check(DriverCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is not allowed", item.getCode())));
        }
        return new ArrayList<>();
    }
}
