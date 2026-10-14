package com.acme.finance.leasing.rightofuse.allocation;

import java.util.ArrayList;
import java.util.List;

public record WeightedRightOfUseAllocationSourceLengthRule(int maxLength) implements WeightedRightOfUseAllocationRule {
    @Override
    public List<String> check(WeightedRightOfUseAllocation item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
