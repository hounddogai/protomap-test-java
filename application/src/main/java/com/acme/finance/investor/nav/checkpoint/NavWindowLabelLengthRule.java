package com.acme.finance.investor.nav.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record NavWindowLabelLengthRule(int maxLength) implements NavWindowRule {
    @Override
    public List<String> check(NavWindow item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
