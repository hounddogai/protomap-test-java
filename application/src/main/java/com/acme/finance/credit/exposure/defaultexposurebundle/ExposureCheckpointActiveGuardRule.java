package com.acme.finance.credit.exposure.defaultexposurebundle;

import java.util.ArrayList;
import java.util.List;

public record ExposureCheckpointActiveGuardRule(int limit) implements ExposureCheckpointRule {
    @Override
    public List<String> check(ExposureCheckpoint item) {
        if (item.isActive() && item.getValueDate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("value date %s exceeds %s while active", item.getValueDate(), limit)));
        }
        return new ArrayList<>();
    }
}
