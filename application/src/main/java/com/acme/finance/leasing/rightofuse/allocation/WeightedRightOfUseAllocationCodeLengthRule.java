package com.acme.finance.leasing.rightofuse.allocation;

import java.util.ArrayList;
import java.util.List;

public record WeightedRightOfUseAllocationCodeLengthRule(int maxLength) implements WeightedRightOfUseAllocationRule {
    @Override
    public List<String> check(WeightedRightOfUseAllocation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
