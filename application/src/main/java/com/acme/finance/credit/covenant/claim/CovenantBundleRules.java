package com.acme.finance.credit.covenant.claim;

import java.util.ArrayList;
import java.util.List;

public final class CovenantBundleRules {
    private CovenantBundleRules() {}

    public static CovenantBundleValidator defaultCovenantBundleValidator() {
        return new CovenantBundleValidator(
                new ArrayList<>(List.of(
                        new CovenantBundleCodeLengthRule(255),
                        new CovenantBundleRequiredNameRule("covenant bundle needs this field"),
                        new CovenantBundlePhoneLengthRule(80))));
    }
}
