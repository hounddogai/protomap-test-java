package com.acme.finance.leasing.rightofuse.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PendingRightOfUseAllocationTitleLengthRule(int maxLength) implements PendingRightOfUseAllocationRule {
    @Override
    public List<String> check(PendingRightOfUseAllocation item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
