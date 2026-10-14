package com.acme.finance.investor.nav.window;

import java.util.ArrayList;
import java.util.List;

public record RollingNavWindowTitleLengthRule(int maxLength) implements RollingNavWindowRule {
    @Override
    public List<String> check(RollingNavWindow item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
