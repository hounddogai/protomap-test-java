package com.acme.finance.leasing.renewal.tier;

import java.util.ArrayList;
import java.util.List;

public record RenewalCycleCodeLengthRule(int maxLength) implements RenewalCycleRule {
    @Override
    public List<String> check(RenewalCycle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
