package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnClaimInterestRateRangeRule(double min, double max) implements StatutoryReturnClaimRule {
    @Override
    public List<String> check(StatutoryReturnClaim item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
