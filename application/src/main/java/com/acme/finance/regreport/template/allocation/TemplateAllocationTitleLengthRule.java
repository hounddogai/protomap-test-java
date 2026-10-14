package com.acme.finance.regreport.template.allocation;

import java.util.ArrayList;
import java.util.List;

public record TemplateAllocationTitleLengthRule(int maxLength) implements TemplateAllocationRule {
    @Override
    public List<String> check(TemplateAllocation item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
