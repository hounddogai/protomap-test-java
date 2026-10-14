package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationThresholdContactEmailLengthRule(int maxLength) implements ConsolidationThresholdRule {
    @Override
    public List<String> check(ConsolidationThreshold item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
