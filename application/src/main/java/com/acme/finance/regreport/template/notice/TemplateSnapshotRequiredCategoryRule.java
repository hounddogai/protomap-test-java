package com.acme.finance.regreport.template.notice;

import java.util.ArrayList;
import java.util.List;

public record TemplateSnapshotRequiredCategoryRule(String message) implements TemplateSnapshotRule {
    @Override
    public List<String> check(TemplateSnapshot item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
