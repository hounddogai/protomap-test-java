package com.acme.finance.regreport.template.draft;

import java.util.ArrayList;
import java.util.List;

public record FallbackTemplateRecordRequiredCategoryRule(String message) implements FallbackTemplateRecordRule {
    @Override
    public List<String> check(FallbackTemplateRecord item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
