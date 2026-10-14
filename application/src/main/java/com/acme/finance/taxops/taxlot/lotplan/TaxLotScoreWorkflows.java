package com.acme.finance.taxops.taxlot.lotplan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxLotScoreWorkflows {
    private TaxLotScoreWorkflows() {}

    public static TaxLotScoreDesk newTaxLotScoreDesk(TaxLotScoreStore store, Clock clock) {
        return new TaxLotScoreDesk(
                store,
                TaxLotScoreRules.defaultTaxLotScoreValidator(),
                clock,
                new ArrayList<>(),
                TaxLotScoreEngines.defaultTaxLotScoreEngine());
    }
}
