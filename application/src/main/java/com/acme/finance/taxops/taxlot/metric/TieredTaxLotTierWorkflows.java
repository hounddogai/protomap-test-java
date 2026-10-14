package com.acme.finance.taxops.taxlot.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredTaxLotTierWorkflows {
    private TieredTaxLotTierWorkflows() {}

    public static TieredTaxLotTierService newTieredTaxLotTierService(TieredTaxLotTierStore store, Clock clock) {
        return new TieredTaxLotTierService(
                store,
                TieredTaxLotTierRules.defaultTieredTaxLotTierValidator(),
                clock,
                new ArrayList<>());
    }
}
