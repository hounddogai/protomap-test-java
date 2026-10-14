package com.acme.finance.revrec.performanceobligation.exception;

import java.util.ArrayList;
import java.util.List;

public record GlobalPerformanceObligationExceptionRequiredChannelRule(
        String message) implements GlobalPerformanceObligationExceptionRule {
    @Override
    public List<String> check(GlobalPerformanceObligationException item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
