package com.acme.finance.regreport.template.policy;

import java.util.ArrayList;
import java.util.List;

public record FallbackTemplateAllocationNotesLengthRule(int maxLength) implements FallbackTemplateAllocationRule {
    @Override
    public List<String> check(FallbackTemplateAllocation item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
