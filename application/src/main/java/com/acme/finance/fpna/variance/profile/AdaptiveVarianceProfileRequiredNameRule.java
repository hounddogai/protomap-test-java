package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveVarianceProfileRequiredNameRule(String message) implements AdaptiveVarianceProfileRule {
    @Override
    public List<String> check(AdaptiveVarianceProfile item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
