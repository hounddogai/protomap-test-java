package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public record GlobalCreditLineTargetWeightRangeRule(double min, double max) implements GlobalCreditLineTargetRule {
    @Override
    public List<String> check(GlobalCreditLineTarget item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
