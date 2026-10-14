package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.List;

public record StrictVarianceThresholdRequiredCodeRule(String message) implements StrictVarianceThresholdRule {
    @Override
    public List<String> check(StrictVarianceThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
