package com.acme.finance.regreport.filing.estimate;

import java.util.ArrayList;
import java.util.List;

public record PrimaryFilingExceptionStartsAtRangeRule(int min, int max) implements PrimaryFilingExceptionRule {
    @Override
    public List<String> check(PrimaryFilingException item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
