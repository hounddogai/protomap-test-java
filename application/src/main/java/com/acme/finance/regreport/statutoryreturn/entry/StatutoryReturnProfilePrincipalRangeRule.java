package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnProfilePrincipalRangeRule(double min, double max) implements StatutoryReturnProfileRule {
    @Override
    public List<String> check(StatutoryReturnProfile item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
