package com.acme.finance.regreport.template.templatenotice;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPrimaryTemplateNoticeAdjuster(
        Registry flags,
        String flag,
        double percent) implements PrimaryTemplateNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PrimaryTemplateNotice item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
