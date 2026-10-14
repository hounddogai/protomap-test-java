package com.acme.finance.credit.creditline.milestone;

import java.util.ArrayList;
import java.util.List;

public record CreditLineMilestoneRequiredCodeRule(String message) implements CreditLineMilestoneRule {
    @Override
    public List<String> check(CreditLineMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
