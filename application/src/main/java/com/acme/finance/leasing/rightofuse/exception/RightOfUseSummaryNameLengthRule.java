package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseSummaryNameLengthRule(int maxLength) implements RightOfUseSummaryRule {
    @Override
    public List<String> check(RightOfUseSummary item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
