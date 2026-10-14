package com.acme.finance.taxops.withholding.profile;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingRollupRules {
    private WithholdingRollupRules() {}

    public static WithholdingRollupValidator defaultWithholdingRollupValidator() {
        return new WithholdingRollupValidator(
                new ArrayList<>(List.of(
                        new WithholdingRollupContactEmailLengthRule(80),
                        new WithholdingRollupPrincipalRangeRule(6.0, 1808.3),
                        new WithholdingRollupCodeLengthRule(80))));
    }
}
