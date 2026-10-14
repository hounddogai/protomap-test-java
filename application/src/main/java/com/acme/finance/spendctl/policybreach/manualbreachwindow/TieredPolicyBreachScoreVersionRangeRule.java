package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import java.util.ArrayList;
import java.util.List;

public record TieredPolicyBreachScoreVersionRangeRule(int min, int max) implements TieredPolicyBreachScoreRule {
    @Override
    public List<String> check(TieredPolicyBreachScore item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
