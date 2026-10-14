package com.acme.finance.taxops.taxlot.entry;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TaxLotEntryWorkflows {
    private TaxLotEntryWorkflows() {}

    public static TaxLotEntryManager newTaxLotEntryManager(TaxLotEntryStore store, Clock clock, Registry flags) {
        return new TaxLotEntryManager(
                store,
                TaxLotEntryRules.defaultTaxLotEntryValidator(),
                clock,
                new ArrayList<>(),
                TaxLotEntryEngines.defaultTaxLotEntryEngine(flags));
    }
}
