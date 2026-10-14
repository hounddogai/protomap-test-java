package com.acme.finance.credit.exposure.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyExposureThresholdAllowedOwnerIdRule(List<String> allowed) implements LegacyExposureThresholdRule {
    @Override
    public List<String> check(LegacyExposureThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is stale", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
