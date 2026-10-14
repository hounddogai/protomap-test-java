package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;
import java.util.List;

public record CappedDriverOverrideSummaryLengthRule(int maxLength) implements CappedDriverOverrideRule {
    @Override
    public List<String> check(CappedDriverOverride item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
