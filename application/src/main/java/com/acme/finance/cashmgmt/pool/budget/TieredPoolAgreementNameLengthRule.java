package com.acme.finance.cashmgmt.pool.budget;

import java.util.ArrayList;
import java.util.List;

public record TieredPoolAgreementNameLengthRule(int maxLength) implements TieredPoolAgreementRule {
    @Override
    public List<String> check(TieredPoolAgreement item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
