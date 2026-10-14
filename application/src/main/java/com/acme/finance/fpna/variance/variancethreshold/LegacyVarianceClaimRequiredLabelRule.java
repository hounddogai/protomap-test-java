package com.acme.finance.fpna.variance.variancethreshold;

import java.util.ArrayList;
import java.util.List;

public record LegacyVarianceClaimRequiredLabelRule(String message) implements LegacyVarianceClaimRule {
    @Override
    public List<String> check(LegacyVarianceClaim item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
