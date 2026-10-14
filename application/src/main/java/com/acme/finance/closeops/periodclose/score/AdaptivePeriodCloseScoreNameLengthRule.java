package com.acme.finance.closeops.periodclose.score;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePeriodCloseScoreNameLengthRule(int maxLength) implements AdaptivePeriodCloseScoreRule {
    @Override
    public List<String> check(AdaptivePeriodCloseScore item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
