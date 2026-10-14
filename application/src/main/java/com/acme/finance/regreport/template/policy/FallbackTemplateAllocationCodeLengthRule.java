package com.acme.finance.regreport.template.policy;

import java.util.ArrayList;
import java.util.List;

public record FallbackTemplateAllocationCodeLengthRule(int maxLength) implements FallbackTemplateAllocationRule {
    @Override
    public List<String> check(FallbackTemplateAllocation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
