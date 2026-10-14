package com.acme.finance.regreport.template.templatemanifest;

import java.util.ArrayList;
import java.util.List;

public record BatchedTemplateSegmentNameLengthRule(int maxLength) implements BatchedTemplateSegmentRule {
    @Override
    public List<String> check(BatchedTemplateSegment item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
