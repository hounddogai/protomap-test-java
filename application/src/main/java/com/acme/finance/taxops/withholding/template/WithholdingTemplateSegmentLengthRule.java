package com.acme.finance.taxops.withholding.template;

import java.util.ArrayList;
import java.util.List;

public record WithholdingTemplateSegmentLengthRule(int maxLength) implements WithholdingTemplateRule {
    @Override
    public List<String> check(WithholdingTemplate item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
