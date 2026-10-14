package com.acme.finance.fpna.variance.draft;

import java.util.ArrayList;
import java.util.List;

public record LenientVarianceAssignmentRequiredCodeRule(String message) implements LenientVarianceAssignmentRule {
    @Override
    public List<String> check(LenientVarianceAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
