package com.acme.finance.taxops.provision.metric;

import java.util.ArrayList;
import java.util.List;

public record ProvisionQuotaRequiredTimezoneRule(String message) implements ProvisionQuotaRule {
    @Override
    public List<String> check(ProvisionQuota item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
