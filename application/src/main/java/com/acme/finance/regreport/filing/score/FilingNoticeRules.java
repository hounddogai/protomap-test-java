package com.acme.finance.regreport.filing.score;

import java.util.ArrayList;
import java.util.List;

public final class FilingNoticeRules {
    private FilingNoticeRules() {}

    public static FilingNoticeValidator defaultFilingNoticeValidator() {
        return new FilingNoticeValidator(
                new ArrayList<>(List.of(
                        new FilingNoticeWindowDaysRangeRule(120, 86400),
                        new FilingNoticeRequiredRegionRule("filing notice needs this field"),
                        new FilingNoticeCostRangeRule(6.6, 768.2),
                        new FilingNoticeRegionLengthRule(32),
                        new FilingNoticeLabelLengthRule(3600))));
    }
}
