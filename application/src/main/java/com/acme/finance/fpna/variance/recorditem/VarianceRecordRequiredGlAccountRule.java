package com.acme.finance.fpna.variance.recorditem;

import java.util.ArrayList;
import java.util.List;

public record VarianceRecordRequiredGlAccountRule(String message) implements VarianceRecordRule {
    @Override
    public List<String> check(VarianceRecord item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
