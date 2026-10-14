package com.acme.finance.regreport.submission.window;

import java.util.ArrayList;
import java.util.List;

public record SubmissionBatchFiscalPeriodLengthRule(int maxLength) implements SubmissionBatchRule {
    @Override
    public List<String> check(SubmissionBatch item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
