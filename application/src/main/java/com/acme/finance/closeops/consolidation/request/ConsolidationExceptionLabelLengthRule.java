package com.acme.finance.closeops.consolidation.request;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationExceptionLabelLengthRule(int maxLength) implements ConsolidationExceptionRule {
    @Override
    public List<String> check(ConsolidationException item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
