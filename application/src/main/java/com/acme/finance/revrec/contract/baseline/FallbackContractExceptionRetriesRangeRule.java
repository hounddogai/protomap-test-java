package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public record FallbackContractExceptionRetriesRangeRule(int min, int max) implements FallbackContractExceptionRule {
    @Override
    public List<String> check(FallbackContractException item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
