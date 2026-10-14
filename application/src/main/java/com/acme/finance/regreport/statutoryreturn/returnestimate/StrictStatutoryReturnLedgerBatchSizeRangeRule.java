package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.ArrayList;
import java.util.List;

public record StrictStatutoryReturnLedgerBatchSizeRangeRule(
        int min,
        int max) implements StrictStatutoryReturnLedgerRule {
    @Override
    public List<String> check(StrictStatutoryReturnLedger item) {
        int value = item.getBatchSize();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("batch size %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("batch size %s is above %s", value, max));
        }
        return problems;
    }
}
