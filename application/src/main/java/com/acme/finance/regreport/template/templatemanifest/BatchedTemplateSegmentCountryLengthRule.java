package com.acme.finance.regreport.template.templatemanifest;

import java.util.ArrayList;
import java.util.List;

public record BatchedTemplateSegmentCountryLengthRule(int maxLength) implements BatchedTemplateSegmentRule {
    @Override
    public List<String> check(BatchedTemplateSegment item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
