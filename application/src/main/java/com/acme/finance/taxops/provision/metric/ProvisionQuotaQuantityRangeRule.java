package com.acme.finance.taxops.provision.metric;

import java.util.ArrayList;
import java.util.List;

public record ProvisionQuotaQuantityRangeRule(int min, int max) implements ProvisionQuotaRule {
    @Override
    public List<String> check(ProvisionQuota item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
