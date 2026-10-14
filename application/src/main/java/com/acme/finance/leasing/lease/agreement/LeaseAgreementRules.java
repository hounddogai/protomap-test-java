package com.acme.finance.leasing.lease.agreement;

import java.util.ArrayList;
import java.util.List;

public final class LeaseAgreementRules {
    private LeaseAgreementRules() {}

    public static LeaseAgreementValidator defaultLeaseAgreementValidator() {
        return new LeaseAgreementValidator(
                new ArrayList<>(List.of(
                        new LeaseAgreementRequiredNotesRule("lease agreement needs a value"),
                        new LeaseAgreementCodeLengthRule(16),
                        new LeaseAgreementRequiredNameRule("lease agreement needs this field"))));
    }
}
