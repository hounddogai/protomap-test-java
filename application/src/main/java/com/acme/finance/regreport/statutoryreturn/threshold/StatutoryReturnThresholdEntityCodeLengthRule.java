package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnThresholdEntityCodeLengthRule(int maxLength) implements StatutoryReturnThresholdRule {
    @Override
    public List<String> check(StatutoryReturnThreshold item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
