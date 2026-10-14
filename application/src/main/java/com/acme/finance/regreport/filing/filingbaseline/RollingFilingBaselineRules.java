package com.acme.finance.regreport.filing.filingbaseline;

import java.util.ArrayList;
import java.util.List;

public final class RollingFilingBaselineRules {
    private RollingFilingBaselineRules() {}

    public static RollingFilingBaselineValidator defaultRollingFilingBaselineValidator() {
        return new RollingFilingBaselineValidator(
                new ArrayList<>(List.of(
                        new RollingFilingBaselineCodeLengthRule(120),
                        new RollingFilingBaselineCostCenterLengthRule(120),
                        new RollingFilingBaselineLedgerCodeLengthRule(255))));
    }
}
