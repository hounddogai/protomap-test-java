package com.acme.finance.closeops.consolidation.request;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationExceptionCodeLengthRule(int maxLength) implements ConsolidationExceptionRule {
    @Override
    public List<String> check(ConsolidationException item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
