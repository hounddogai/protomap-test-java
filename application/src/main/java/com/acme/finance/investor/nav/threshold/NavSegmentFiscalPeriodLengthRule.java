package com.acme.finance.investor.nav.threshold;

import java.util.ArrayList;
import java.util.List;

public record NavSegmentFiscalPeriodLengthRule(int maxLength) implements NavSegmentRule {
    @Override
    public List<String> check(NavSegment item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
