package com.acme.finance.credit.covenant.agreement;

import java.util.ArrayList;
import java.util.List;

public final class CovenantAgreementRules {
    private CovenantAgreementRules() {}

    public static CovenantAgreementValidator defaultCovenantAgreementValidator() {
        return new CovenantAgreementValidator(
                new ArrayList<>(List.of(
                        new CovenantAgreementRequiredLabelRule("covenant agreement needs a value"),
                        new CovenantAgreementRequiredExternalRefRule("covenant agreement needs a value"),
                        new CovenantAgreementCodeLengthRule(86400),
                        new CovenantAgreementValueDateRangeRule(16, 120),
                        new CovenantAgreementRequiredCodeRule("covenant agreement needs a value"))));
    }
}
