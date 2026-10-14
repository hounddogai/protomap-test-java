package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingCreditLineSlotWorkflows {
    private PendingCreditLineSlotWorkflows() {}

    public static PendingCreditLineSlotWorkflow newPendingCreditLineSlotWorkflow(PendingCreditLineSlotStore store, Clock clock) {
        return new PendingCreditLineSlotWorkflow(
                store,
                PendingCreditLineSlotRules.defaultPendingCreditLineSlotValidator(),
                clock,
                new ArrayList<>(),
                PendingCreditLineSlotEngines.defaultPendingCreditLineSlotEngine());
    }
}
