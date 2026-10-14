package com.acme.finance.credit.exposure.defaultexposurebundle;

import java.util.ArrayList;
import java.util.List;

public record ExposureCheckpointRequiredCodeRule(String message) implements ExposureCheckpointRule {
    @Override
    public List<String> check(ExposureCheckpoint item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
