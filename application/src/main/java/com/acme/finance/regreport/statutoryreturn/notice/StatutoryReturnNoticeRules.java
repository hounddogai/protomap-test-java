package com.acme.finance.regreport.statutoryreturn.notice;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnNoticeRules {
    private StatutoryReturnNoticeRules() {}

    public static StatutoryReturnNoticeValidator defaultStatutoryReturnNoticeValidator() {
        return new StatutoryReturnNoticeValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnNoticeNameLengthRule(80),
                        new StatutoryReturnNoticeRateRangeRule(5.2, 4474.1),
                        new StatutoryReturnNoticeAllowedNameRule(new ArrayList<>(List.of("legacy", "rolling"))),
                        new StatutoryReturnNoticeLimitRangeRule(32, 86400),
                        new StatutoryReturnNoticeCodeLengthRule(3600),
                        new StatutoryReturnNoticeRequiredNameRule("statutory return notice needs this field"))));
    }
}
