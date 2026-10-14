package com.acme.finance.regreport.template.notice;

import java.util.ArrayList;
import java.util.List;

public record TemplateSnapshotCategoryLengthRule(int maxLength) implements TemplateSnapshotRule {
    @Override
    public List<String> check(TemplateSnapshot item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
