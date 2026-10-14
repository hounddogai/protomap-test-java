package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;
import java.util.List;

public final class StrictTaxLotAgreementRules {
    private StrictTaxLotAgreementRules() {}

    public static StrictTaxLotAgreementValidator defaultStrictTaxLotAgreementValidator() {
        return new StrictTaxLotAgreementValidator(
                new ArrayList<>(List.of(
                        new StrictTaxLotAgreementAllowedOwnerIdRule(new ArrayList<>(List.of("strict", "global", "fallback"))),
                        new StrictTaxLotAgreementGlAccountLengthRule(255),
                        new StrictTaxLotAgreementRequiredCodeRule("strict tax lot agreement needs an entry"),
                        new StrictTaxLotAgreementTitleLengthRule(120))));
    }
}
