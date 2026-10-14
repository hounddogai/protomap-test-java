package com.acme.finance.investor.nav.recorditem;

import java.util.ArrayList;
import java.util.List;

public record WeightedNavExceptionLabelLengthRule(int maxLength) implements WeightedNavExceptionRule {
    @Override
    public List<String> check(WeightedNavException item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
