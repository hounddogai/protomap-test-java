package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.List;

public record StrictStatutoryReturnThresholdDescriptionLengthRule(
        int maxLength) implements StrictStatutoryReturnThresholdRule {
    @Override
    public List<String> check(StrictStatutoryReturnThreshold item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
