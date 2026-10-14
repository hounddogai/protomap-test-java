package com.acme.finance.closeops.consolidation.agreement;

import java.util.ArrayList;
import java.util.List;

public final class PendingConsolidationAgreementRules {
    private PendingConsolidationAgreementRules() {}

    public static PendingConsolidationAgreementValidator defaultPendingConsolidationAgreementValidator() {
        return new PendingConsolidationAgreementValidator(
                new ArrayList<>(List.of(
                        new PendingConsolidationAgreementChecksumLengthRule(80),
                        new PendingConsolidationAgreementCodePrefixRule("ACM"),
                        new PendingConsolidationAgreementRequiredTitleRule("pending consolidation agreement needs this field"),
                        new PendingConsolidationAgreementContactEmailLengthRule(120))));
    }
}
