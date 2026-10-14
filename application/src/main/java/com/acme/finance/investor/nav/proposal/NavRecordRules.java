package com.acme.finance.investor.nav.proposal;

import java.util.ArrayList;
import java.util.List;

public final class NavRecordRules {
    private NavRecordRules() {}

    public static NavRecordValidator defaultNavRecordValidator() {
        return new NavRecordValidator(
                new ArrayList<>(List.of(
                        new NavRecordCodeLengthRule(255),
                        new NavRecordRequiredCodeRule("nav record needs a value"),
                        new NavRecordLabelLengthRule(32),
                        new NavRecordCeilingRangeRule(5.4, 398.1),
                        new NavRecordExposureRangeRule(5.0, 2816.9))));
    }
}
