package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictTaxLotAgreementWorkflows {
    private StrictTaxLotAgreementWorkflows() {}

    public static StrictTaxLotAgreementService newStrictTaxLotAgreementService(StrictTaxLotAgreementStore store, Clock clock) {
        return new StrictTaxLotAgreementService(
                store,
                StrictTaxLotAgreementRules.defaultStrictTaxLotAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
