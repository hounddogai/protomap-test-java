package com.acme.finance.regreport.template.allocation;

import java.util.ArrayList;
import java.util.List;

public record TemplateAllocationCodeLengthRule(int maxLength) implements TemplateAllocationRule {
    @Override
    public List<String> check(TemplateAllocation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
