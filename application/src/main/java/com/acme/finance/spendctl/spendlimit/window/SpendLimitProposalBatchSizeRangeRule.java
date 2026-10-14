package com.acme.finance.spendctl.spendlimit.window;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitProposalBatchSizeRangeRule(int min, int max) implements SpendLimitProposalRule {
    @Override
    public List<String> check(SpendLimitProposal item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
