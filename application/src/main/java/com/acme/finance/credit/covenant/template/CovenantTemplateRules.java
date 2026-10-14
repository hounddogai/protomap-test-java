package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.List;

public final class CovenantTemplateRules {
    private CovenantTemplateRules() {}

    public static CovenantTemplateValidator defaultCovenantTemplateValidator() {
        return new CovenantTemplateValidator(
                new ArrayList<>(List.of(
                        new CovenantTemplateSequenceRangeRule(255, 86400),
                        new CovenantTemplateRequiredEntityCodeRule("covenant template needs this field"),
                        new CovenantTemplateCodeLengthRule(80),
                        new CovenantTemplateGraceDaysRangeRule(32, 64))));
    }
}
