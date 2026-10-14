package com.acme.finance.taxops.taxlot.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxLotRequestWorkflows {
    private TaxLotRequestWorkflows() {}

    public static TaxLotRequestManager newTaxLotRequestManager(TaxLotRequestStore store, Clock clock) {
        return new TaxLotRequestManager(
                store,
                TaxLotRequestRules.defaultTaxLotRequestValidator(),
                clock,
                new ArrayList<>(),
                TaxLotRequestEngines.defaultTaxLotRequestEngine());
    }
}
