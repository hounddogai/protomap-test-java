package com.acme.finance.taxops.taxlot.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxLotMetricWorkflows {
    private TaxLotMetricWorkflows() {}

    public static TaxLotMetricDesk newTaxLotMetricDesk(TaxLotMetricStore store, Clock clock) {
        return new TaxLotMetricDesk(store, TaxLotMetricRules.defaultTaxLotMetricValidator(), clock, new ArrayList<>());
    }
}
