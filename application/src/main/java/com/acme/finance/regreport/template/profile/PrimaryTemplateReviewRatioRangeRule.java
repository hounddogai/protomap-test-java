package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.List;

public record PrimaryTemplateReviewRatioRangeRule(double min, double max) implements PrimaryTemplateReviewRule {
    @Override
    public List<String> check(PrimaryTemplateReview item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
