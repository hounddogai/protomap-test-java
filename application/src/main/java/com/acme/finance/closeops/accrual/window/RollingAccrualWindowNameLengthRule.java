package com.acme.finance.closeops.accrual.window;

import java.util.ArrayList;
import java.util.List;

public record RollingAccrualWindowNameLengthRule(int maxLength) implements RollingAccrualWindowRule {
    @Override
    public List<String> check(RollingAccrualWindow item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
