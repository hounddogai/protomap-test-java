package com.acme.finance.regreport.template.item;

import java.util.ArrayList;
import java.util.List;

public record TemplateItemBatchSizeRangeRule(int min, int max) implements TemplateItemRule {
    @Override
    public List<String> check(TemplateItem item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
