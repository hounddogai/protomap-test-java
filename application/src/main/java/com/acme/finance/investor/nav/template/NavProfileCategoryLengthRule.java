package com.acme.finance.investor.nav.template;

import java.util.ArrayList;
import java.util.List;

public record NavProfileCategoryLengthRule(int maxLength) implements NavProfileRule {
    @Override
    public List<String> check(NavProfile item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
