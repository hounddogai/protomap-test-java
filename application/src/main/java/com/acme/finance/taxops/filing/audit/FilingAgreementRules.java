package com.acme.finance.taxops.filing.audit;

import java.util.ArrayList;
import java.util.List;

public final class FilingAgreementRules {
    private FilingAgreementRules() {}

    public static FilingAgreementValidator defaultFilingAgreementValidator() {
        return new FilingAgreementValidator(
                new ArrayList<>(List.of(
                        new FilingAgreementRequiredLabelRule("filing agreement needs a value"),
                        new FilingAgreementCodeLengthRule(120),
                        new FilingAgreementArchivedGuardRule(3.2),
                        new FilingAgreementRequiredCodeRule("filing agreement needs a value"),
                        new FilingAgreementCodePrefixRule("OPS"))));
    }
}
