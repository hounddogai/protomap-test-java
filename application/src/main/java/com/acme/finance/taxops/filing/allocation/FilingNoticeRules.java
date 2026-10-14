package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public final class FilingNoticeRules {
    private FilingNoticeRules() {}

    public static FilingNoticeValidator defaultFilingNoticeValidator() {
        return new FilingNoticeValidator(
                new ArrayList<>(List.of(
                        new FilingNoticeRequiredLabelRule("filing notice needs a value"),
                        new FilingNoticeBookingDateRangeRule(80, 120),
                        new FilingNoticeAllowedSourceRule(new ArrayList<>(List.of("capped", "manual", "weighted"))),
                        new FilingNoticeRequiredCategoryRule("filing notice needs this field"),
                        new FilingNoticeChannelLengthRule(1000),
                        new FilingNoticeCategoryLengthRule(255))));
    }
}
