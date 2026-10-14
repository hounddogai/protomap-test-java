package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTemplateReviewAdjuster(
        Registry flags,
        String flag,
        double percent) implements TemplateReviewAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TemplateReview item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
