package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSubmissionAuditAdjuster(double step) implements SubmissionAuditFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SubmissionAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
