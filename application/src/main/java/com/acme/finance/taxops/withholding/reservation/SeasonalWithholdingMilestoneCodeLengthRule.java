package com.acme.finance.taxops.withholding.reservation;

import java.util.ArrayList;
import java.util.List;

public record SeasonalWithholdingMilestoneCodeLengthRule(int maxLength) implements SeasonalWithholdingMilestoneRule {
    @Override
    public List<String> check(SeasonalWithholdingMilestone item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
