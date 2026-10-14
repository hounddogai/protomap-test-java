package com.acme.finance.regreport.submission.draft;

public record PercentSubmissionAuditAdjuster(double percent) implements SubmissionAuditFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SubmissionAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
