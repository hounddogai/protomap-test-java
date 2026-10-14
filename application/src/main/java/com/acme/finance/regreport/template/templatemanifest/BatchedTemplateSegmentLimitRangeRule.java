package com.acme.finance.regreport.template.templatemanifest;

import java.util.ArrayList;
import java.util.List;

public record BatchedTemplateSegmentLimitRangeRule(int min, int max) implements BatchedTemplateSegmentRule {
    @Override
    public List<String> check(BatchedTemplateSegment item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
