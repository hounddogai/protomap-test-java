package com.acme.finance.taxops.provision.metric;

import java.util.ArrayList;
import java.util.List;

public record ProvisionBaselineActiveGuardRule(int limit) implements ProvisionBaselineRule {
    @Override
    public List<String> check(ProvisionBaseline item) {
        if (item.isActive() && item.getRetries() > limit) {
            return new ArrayList<>(List.of(
                    String.format("retries %s exceeds %s while active", item.getRetries(), limit)));
        }
        return new ArrayList<>();
    }
}
