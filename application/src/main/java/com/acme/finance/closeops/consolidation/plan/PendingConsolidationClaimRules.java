package com.acme.finance.closeops.consolidation.plan;

import java.util.ArrayList;
import java.util.List;

public final class PendingConsolidationClaimRules {
    private PendingConsolidationClaimRules() {}

    public static PendingConsolidationClaimValidator defaultPendingConsolidationClaimValidator() {
        return new PendingConsolidationClaimValidator(
                new ArrayList<>(List.of(
                        new PendingConsolidationClaimNotesLengthRule(1000),
                        new PendingConsolidationClaimRequiredInvoiceRefRule("pending consolidation claim needs a value"),
                        new PendingConsolidationClaimNameLengthRule(3600),
                        new PendingConsolidationClaimCodeLengthRule(16),
                        new PendingConsolidationClaimRequiredNameRule("pending consolidation claim needs an entry"))));
    }
}
