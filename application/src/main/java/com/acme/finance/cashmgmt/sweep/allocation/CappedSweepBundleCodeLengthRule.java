package com.acme.finance.cashmgmt.sweep.allocation;

import java.util.ArrayList;
import java.util.List;

public record CappedSweepBundleCodeLengthRule(int maxLength) implements CappedSweepBundleRule {
    @Override
    public List<String> check(CappedSweepBundle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
