package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.List;

public record LegacyVarianceProfileRequiredCounterpartyRule(String message) implements LegacyVarianceProfileRule {
    @Override
    public List<String> check(LegacyVarianceProfile item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
