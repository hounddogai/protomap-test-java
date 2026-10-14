package com.acme.finance.fpna.variance.variancegroup;

import java.util.ArrayList;
import java.util.List;

public record PrimaryVarianceGroupRequiredTitleRule(String message) implements PrimaryVarianceGroupRule {
    @Override
    public List<String> check(PrimaryVarianceGroup item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
