package com.acme.finance.fpna.variance.variancethreshold;

import java.util.ArrayList;
import java.util.List;

public record CappedVarianceItemAttemptsRangeRule(int min, int max) implements CappedVarianceItemRule {
    @Override
    public List<String> check(CappedVarianceItem item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
