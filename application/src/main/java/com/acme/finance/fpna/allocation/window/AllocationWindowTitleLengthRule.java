package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;

public record AllocationWindowTitleLengthRule(int maxLength) implements AllocationWindowRule {
    @Override
    public List<String> check(AllocationWindow item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
