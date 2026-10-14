package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.flags.Registry;

public record FlaggedStrictSubmissionExceptionAdjuster(
        Registry flags,
        String flag,
        double percent) implements StrictSubmissionExceptionModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(StrictSubmissionException item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
