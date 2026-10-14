package com.acme.finance.leasing.rightofuse.segment;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseVarianceTitleLengthRule(int maxLength) implements RightOfUseVarianceRule {
    @Override
    public List<String> check(RightOfUseVariance item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
