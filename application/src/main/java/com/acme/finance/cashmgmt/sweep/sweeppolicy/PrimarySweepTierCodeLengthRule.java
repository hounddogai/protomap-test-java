package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.ArrayList;
import java.util.List;

public record PrimarySweepTierCodeLengthRule(int maxLength) implements PrimarySweepTierRule {
    @Override
    public List<String> check(PrimarySweepTier item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
