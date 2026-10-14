package com.acme.finance.fpna.variance.bundle;

import java.util.ArrayList;
import java.util.List;

public record VarianceQuotaRequiredNameRule(String message) implements VarianceQuotaRule {
    @Override
    public List<String> check(VarianceQuota item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
