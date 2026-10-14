package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.List;

public record GlobalDistributionProfileCodeLengthRule(int maxLength) implements GlobalDistributionProfileRule {
    @Override
    public List<String> check(GlobalDistributionProfile item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
