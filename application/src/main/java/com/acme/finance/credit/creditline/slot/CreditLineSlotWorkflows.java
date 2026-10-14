package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CreditLineSlotWorkflows {
    private CreditLineSlotWorkflows() {}

    public static CreditLineSlotManager newCreditLineSlotManager(CreditLineSlotStore store, Clock clock, Registry flags) {
        return new CreditLineSlotManager(
                store,
                CreditLineSlotRules.defaultCreditLineSlotValidator(),
                clock,
                new ArrayList<>(),
                CreditLineSlotEngines.defaultCreditLineSlotEngine(flags));
    }
}
