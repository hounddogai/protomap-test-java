package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TemplateReviewCodePrefixRule(String prefix) implements TemplateReviewRule {
    @Override
    public List<String> check(TemplateReview item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
