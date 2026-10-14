package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record TieredPerformanceObligationExceptionChannelLengthRule(
        int maxLength) implements TieredPerformanceObligationExceptionRule {
    @Override
    public List<String> check(TieredPerformanceObligationException item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
