package com.acme.finance.fpna.variance.group;

import java.util.ArrayList;
import java.util.List;

public record VarianceGroupTitleLengthRule(int maxLength) implements VarianceGroupRule {
    @Override
    public List<String> check(VarianceGroup item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
