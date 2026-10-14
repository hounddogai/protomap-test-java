package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingAuditRules {
    private WithholdingAuditRules() {}

    public static WithholdingAuditValidator defaultWithholdingAuditValidator() {
        return new WithholdingAuditValidator(
                new ArrayList<>(List.of(
                        new WithholdingAuditRequiredCodeRule("withholding audit needs a value"),
                        new WithholdingAuditCapacityRangeRule(64, 1000),
                        new WithholdingAuditValueDateRangeRule(1000, 3600))));
    }
}
