package com.acme.finance.regreport.template.notice;

import java.util.ArrayList;
import java.util.List;

public record TemplateSegmentCodeLengthRule(int maxLength) implements TemplateSegmentRule {
    @Override
    public List<String> check(TemplateSegment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
