package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public record CappedFilingAllocationTitleLengthRule(int maxLength) implements CappedFilingAllocationRule {
    @Override
    public List<String> check(CappedFilingAllocation item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
