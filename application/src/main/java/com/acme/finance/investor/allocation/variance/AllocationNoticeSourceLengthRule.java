package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record AllocationNoticeSourceLengthRule(int maxLength) implements AllocationNoticeRule {
    @Override
    public List<String> check(AllocationNotice item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
