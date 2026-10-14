package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.List;

public record WeightedSubmissionCycleRequiredLedgerCodeRule(String message) implements WeightedSubmissionCycleRule {
    @Override
    public List<String> check(WeightedSubmissionCycle item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
