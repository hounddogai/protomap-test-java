package com.acme.finance.investor.distribution.variance;

import java.util.ArrayList;
import java.util.List;

public record DistributionRequestCodeLengthRule(int maxLength) implements DistributionRequestRule {
    @Override
    public List<String> check(DistributionRequest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
