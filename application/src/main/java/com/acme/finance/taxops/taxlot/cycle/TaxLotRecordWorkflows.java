package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxLotRecordWorkflows {
    private TaxLotRecordWorkflows() {}

    public static TaxLotRecordWorkflow newTaxLotRecordWorkflow(TaxLotRecordStore store, Clock clock) {
        return new TaxLotRecordWorkflow(
                store,
                TaxLotRecordRules.defaultTaxLotRecordValidator(),
                clock,
                new ArrayList<>(),
                TaxLotRecordEngines.defaultTaxLotRecordEngine());
    }
}
