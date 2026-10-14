package com.acme.finance.regreport.submission.submissionrequest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedStrictSubmissionRequestAdjuster(
        Registry flags,
        String flag,
        double percent) implements StrictSubmissionRequestStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(StrictSubmissionRequest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
