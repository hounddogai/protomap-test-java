package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record AllocationNoticeRequiredUnitRule(String message) implements AllocationNoticeRule {
    @Override
    public List<String> check(AllocationNotice item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
