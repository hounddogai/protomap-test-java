package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TaxReturnSlotWorkflows {
    private TaxReturnSlotWorkflows() {}

    public static TaxReturnSlotDesk newTaxReturnSlotDesk(TaxReturnSlotStore store, Clock clock, Registry flags) {
        return new TaxReturnSlotDesk(
                store,
                TaxReturnSlotRules.defaultTaxReturnSlotValidator(),
                clock,
                new ArrayList<>(),
                TaxReturnSlotEngines.defaultTaxReturnSlotEngine(flags));
    }
}
