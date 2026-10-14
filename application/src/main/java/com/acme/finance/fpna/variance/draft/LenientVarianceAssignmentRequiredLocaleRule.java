package com.acme.finance.fpna.variance.draft;

import java.util.ArrayList;
import java.util.List;

public record LenientVarianceAssignmentRequiredLocaleRule(String message) implements LenientVarianceAssignmentRule {
    @Override
    public List<String> check(LenientVarianceAssignment item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
