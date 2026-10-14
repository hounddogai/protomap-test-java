package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.List;

public record StrictStatutoryReturnThresholdCodeLengthRule(
        int maxLength) implements StrictStatutoryReturnThresholdRule {
    @Override
    public List<String> check(StrictStatutoryReturnThreshold item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
