package com.acme.finance.credit.rating.snapshot;

import java.util.ArrayList;
import java.util.List;

public record CappedRatingMilestoneCodeLengthRule(int maxLength) implements CappedRatingMilestoneRule {
    @Override
    public List<String> check(CappedRatingMilestone item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
