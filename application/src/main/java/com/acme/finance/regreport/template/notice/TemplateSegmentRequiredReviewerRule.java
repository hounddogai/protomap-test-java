package com.acme.finance.regreport.template.notice;

import java.util.ArrayList;
import java.util.List;

public record TemplateSegmentRequiredReviewerRule(String message) implements TemplateSegmentRule {
    @Override
    public List<String> check(TemplateSegment item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
