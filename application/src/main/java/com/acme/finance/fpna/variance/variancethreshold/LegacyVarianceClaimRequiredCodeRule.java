package com.acme.finance.fpna.variance.variancethreshold;

import java.util.ArrayList;
import java.util.List;

public record LegacyVarianceClaimRequiredCodeRule(String message) implements LegacyVarianceClaimRule {
    @Override
    public List<String> check(LegacyVarianceClaim item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
