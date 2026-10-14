package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.List;

public record PrimaryTemplateReviewEndsAtRangeRule(int min, int max) implements PrimaryTemplateReviewRule {
    @Override
    public List<String> check(PrimaryTemplateReview item) {
        int value = item.getEndsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ends at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ends at %s is above %s", value, max));
        }
        return problems;
    }
}
