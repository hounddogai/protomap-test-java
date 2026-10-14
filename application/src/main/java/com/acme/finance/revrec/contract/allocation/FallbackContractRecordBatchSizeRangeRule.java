package com.acme.finance.revrec.contract.allocation;

import java.util.ArrayList;
import java.util.List;

public record FallbackContractRecordBatchSizeRangeRule(int min, int max) implements FallbackContractRecordRule {
    @Override
    public List<String> check(FallbackContractRecord item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
