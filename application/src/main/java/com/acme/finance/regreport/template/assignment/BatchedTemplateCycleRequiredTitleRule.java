package com.acme.finance.regreport.template.assignment;

import java.util.ArrayList;
import java.util.List;

public record BatchedTemplateCycleRequiredTitleRule(String message) implements BatchedTemplateCycleRule {
    @Override
    public List<String> check(BatchedTemplateCycle item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
