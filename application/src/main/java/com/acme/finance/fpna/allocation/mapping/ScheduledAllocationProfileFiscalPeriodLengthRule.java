package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.List;

public record ScheduledAllocationProfileFiscalPeriodLengthRule(
        int maxLength) implements ScheduledAllocationProfileRule {
    @Override
    public List<String> check(ScheduledAllocationProfile item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
