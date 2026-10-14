package com.acme.finance.fpna.variance.group;

import java.util.ArrayList;
import java.util.List;

public record VarianceAssignmentRequiredGlAccountRule(String message) implements VarianceAssignmentRule {
    @Override
    public List<String> check(VarianceAssignment item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
