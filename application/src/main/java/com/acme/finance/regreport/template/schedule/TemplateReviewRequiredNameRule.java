package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;

public record TemplateReviewRequiredNameRule(String message) implements TemplateReviewRule {
    @Override
    public List<String> check(TemplateReview item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
