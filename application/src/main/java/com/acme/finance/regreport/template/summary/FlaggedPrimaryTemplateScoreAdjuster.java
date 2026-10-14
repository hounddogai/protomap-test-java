package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPrimaryTemplateScoreAdjuster(
        Registry flags,
        String flag,
        double percent) implements PrimaryTemplateScoreFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PrimaryTemplateScore item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
