package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;

public record GlobalExposureMappingArchivedGuardRule(double limit) implements GlobalExposureMappingRule {
    @Override
    public List<String> check(GlobalExposureMapping item) {
        if (item.isArchived() && item.getCost() > limit) {
            return new ArrayList<>(List.of(String.format("cost %s exceeds %s while archived", item.getCost(), limit)));
        }
        return new ArrayList<>();
    }
}
