package com.acme.finance.fpna.variance.variancegroup;

import java.util.ArrayList;
import java.util.List;

public record PrimaryVarianceGroupRequiredCodeRule(String message) implements PrimaryVarianceGroupRule {
    @Override
    public List<String> check(PrimaryVarianceGroup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
