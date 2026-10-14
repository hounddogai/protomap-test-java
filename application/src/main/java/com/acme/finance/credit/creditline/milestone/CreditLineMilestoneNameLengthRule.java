package com.acme.finance.credit.creditline.milestone;

import java.util.ArrayList;
import java.util.List;

public record CreditLineMilestoneNameLengthRule(int maxLength) implements CreditLineMilestoneRule {
    @Override
    public List<String> check(CreditLineMilestone item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
