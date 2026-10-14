package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;

public record TemplateReviewRequiredFiscalPeriodRule(String message) implements TemplateReviewRule {
    @Override
    public List<String> check(TemplateReview item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
