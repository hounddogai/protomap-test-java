package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveReceiptClaimSequenceRangeRule(int min, int max) implements AdaptiveReceiptClaimRule {
    @Override
    public List<String> check(AdaptiveReceiptClaim item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
