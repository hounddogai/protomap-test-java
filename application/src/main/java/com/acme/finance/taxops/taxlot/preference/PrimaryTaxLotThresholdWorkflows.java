package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PrimaryTaxLotThresholdWorkflows {
    private PrimaryTaxLotThresholdWorkflows() {}

    public static PrimaryTaxLotThresholdDesk newPrimaryTaxLotThresholdDesk(PrimaryTaxLotThresholdStore store, Clock clock, Registry flags) {
        return new PrimaryTaxLotThresholdDesk(
                store,
                PrimaryTaxLotThresholdRules.defaultPrimaryTaxLotThresholdValidator(),
                clock,
                new ArrayList<>(),
                PrimaryTaxLotThresholdEngines.defaultPrimaryTaxLotThresholdEngine(flags));
    }
}
