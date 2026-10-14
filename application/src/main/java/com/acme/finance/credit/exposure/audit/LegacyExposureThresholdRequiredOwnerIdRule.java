package com.acme.finance.credit.exposure.audit;

import java.util.ArrayList;
import java.util.List;

public record LegacyExposureThresholdRequiredOwnerIdRule(String message) implements LegacyExposureThresholdRule {
    @Override
    public List<String> check(LegacyExposureThreshold item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
