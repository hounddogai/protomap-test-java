package com.acme.finance.leasing.rightofuse.segment;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseVarianceDescriptionLengthRule(int maxLength) implements RightOfUseVarianceRule {
    @Override
    public List<String> check(RightOfUseVariance item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
