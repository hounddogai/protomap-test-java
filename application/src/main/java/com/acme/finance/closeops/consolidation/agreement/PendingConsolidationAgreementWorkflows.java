package com.acme.finance.closeops.consolidation.agreement;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingConsolidationAgreementWorkflows {
    private PendingConsolidationAgreementWorkflows() {}

    public static PendingConsolidationAgreementDesk newPendingConsolidationAgreementDesk(PendingConsolidationAgreementStore store, Clock clock) {
        return new PendingConsolidationAgreementDesk(
                store,
                PendingConsolidationAgreementRules.defaultPendingConsolidationAgreementValidator(),
                clock,
                new ArrayList<>(),
                PendingConsolidationAgreementEngines.defaultPendingConsolidationAgreementEngine());
    }
}
