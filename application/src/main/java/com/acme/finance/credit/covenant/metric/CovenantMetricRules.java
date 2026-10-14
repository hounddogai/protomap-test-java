package com.acme.finance.credit.covenant.metric;

import java.util.ArrayList;
import java.util.List;

public final class CovenantMetricRules {
    private CovenantMetricRules() {}

    public static CovenantMetricValidator defaultCovenantMetricValidator() {
        return new CovenantMetricValidator(
                new ArrayList<>(List.of(
                        new CovenantMetricEntityCodeLengthRule(255),
                        new CovenantMetricRequiredEntityCodeRule("covenant metric needs a value"),
                        new CovenantMetricChecksumLengthRule(86400),
                        new CovenantMetricRequiredNameRule("covenant metric needs this field"),
                        new CovenantMetricDurationMinutesRangeRule(120, 120),
                        new CovenantMetricCodePrefixRule("Q"))));
    }
}
