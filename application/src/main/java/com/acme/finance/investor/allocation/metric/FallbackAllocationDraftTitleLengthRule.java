package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.List;

public record FallbackAllocationDraftTitleLengthRule(int maxLength) implements FallbackAllocationDraftRule {
    @Override
    public List<String> check(FallbackAllocationDraft item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
