package com.acme.finance.regreport.filing.template;

import java.util.ArrayList;
import java.util.List;

public record FilingTemplateStartsAtRangeRule(int min, int max) implements FilingTemplateRule {
    @Override
    public List<String> check(FilingTemplate item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
