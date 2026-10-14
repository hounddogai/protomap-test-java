package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LenientTaxReturnDraftWorkflows {
    private LenientTaxReturnDraftWorkflows() {}

    public static LenientTaxReturnDraftWorkflow newLenientTaxReturnDraftWorkflow(LenientTaxReturnDraftStore store, Clock clock, Registry flags) {
        return new LenientTaxReturnDraftWorkflow(
                store,
                LenientTaxReturnDraftRules.defaultLenientTaxReturnDraftValidator(),
                clock,
                new ArrayList<>(),
                LenientTaxReturnDraftEngines.defaultLenientTaxReturnDraftEngine(flags));
    }
}
