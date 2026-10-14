package com.acme.finance.cashmgmt.pool.audit;

import java.util.ArrayList;
import java.util.List;

public record RegionalPoolTierPhoneLengthRule(int maxLength) implements RegionalPoolTierRule {
    @Override
    public List<String> check(RegionalPoolTier item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
