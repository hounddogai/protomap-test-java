package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;

public record ManualRatingEntryApprovalLimitRangeRule(double min, double max) implements ManualRatingEntryRule {
    @Override
    public List<String> check(ManualRatingEntry item) {
        double value = item.getApprovalLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("approval limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("approval limit %s is above %s", value, max));
        }
        return problems;
    }
}
