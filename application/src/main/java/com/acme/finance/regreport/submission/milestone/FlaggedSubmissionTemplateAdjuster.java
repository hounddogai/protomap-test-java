package com.acme.finance.regreport.submission.milestone;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSubmissionTemplateAdjuster(
        Registry flags,
        String flag,
        double percent) implements SubmissionTemplateModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SubmissionTemplate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
