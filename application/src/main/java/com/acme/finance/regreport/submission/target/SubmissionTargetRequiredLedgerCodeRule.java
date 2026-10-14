package com.acme.finance.regreport.submission.target;

import java.util.ArrayList;
import java.util.List;

public record SubmissionTargetRequiredLedgerCodeRule(String message) implements SubmissionTargetRule {
    @Override
    public List<String> check(SubmissionTarget item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
