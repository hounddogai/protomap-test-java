package com.acme.finance.investor.allocation.window;

import java.util.ArrayList;
import java.util.List;

public record AllocationWindowSourceLengthRule(int maxLength) implements AllocationWindowRule {
    @Override
    public List<String> check(AllocationWindow item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
