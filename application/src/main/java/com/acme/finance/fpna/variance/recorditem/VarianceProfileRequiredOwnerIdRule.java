package com.acme.finance.fpna.variance.recorditem;

import java.util.ArrayList;
import java.util.List;

public record VarianceProfileRequiredOwnerIdRule(String message) implements VarianceProfileRule {
    @Override
    public List<String> check(VarianceProfile item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
