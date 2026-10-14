package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.flags.Registry;

public record FlaggedValidationNoticeAdjuster(
        Registry flags,
        String flag,
        double percent) implements ValidationNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ValidationNotice item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
