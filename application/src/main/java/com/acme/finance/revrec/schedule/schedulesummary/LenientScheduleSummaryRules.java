package com.acme.finance.revrec.schedule.schedulesummary;

import java.util.ArrayList;
import java.util.List;

public final class LenientScheduleSummaryRules {
    private LenientScheduleSummaryRules() {}

    public static LenientScheduleSummaryValidator defaultLenientScheduleSummaryValidator() {
        return new LenientScheduleSummaryValidator(
                new ArrayList<>(List.of(
                        new LenientScheduleSummaryNameLengthRule(16),
                        new LenientScheduleSummaryCodePrefixRule("X"),
                        new LenientScheduleSummaryContactEmailLengthRule(120))));
    }
}
