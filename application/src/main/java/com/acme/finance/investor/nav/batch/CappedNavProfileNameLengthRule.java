package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public record CappedNavProfileNameLengthRule(int maxLength) implements CappedNavProfileRule {
    @Override
    public List<String> check(CappedNavProfile item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
