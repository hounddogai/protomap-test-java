package com.acme.finance.fpna.variance.baseline;

import java.util.ArrayList;
import java.util.List;

public record LenientVarianceMilestoneRequiredChecksumRule(String message) implements LenientVarianceMilestoneRule {
    @Override
    public List<String> check(LenientVarianceMilestone item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
