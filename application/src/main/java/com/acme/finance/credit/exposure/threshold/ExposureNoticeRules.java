package com.acme.finance.credit.exposure.threshold;

import java.util.ArrayList;
import java.util.List;

public final class ExposureNoticeRules {
    private ExposureNoticeRules() {}

    public static ExposureNoticeValidator defaultExposureNoticeValidator() {
        return new ExposureNoticeValidator(
                new ArrayList<>(List.of(
                        new ExposureNoticeMarginRangeRule(6.2, 3781.6),
                        new ExposureNoticeRequiredTitleRule("exposure notice needs this field"),
                        new ExposureNoticeMinimumRangeRule(1.5, 3562.4),
                        new ExposureNoticeTitleLengthRule(64),
                        new ExposureNoticeCodePrefixRule("REF"),
                        new ExposureNoticeAllowedTitleRule(new ArrayList<>(List.of("default", "default"))))));
    }
}
