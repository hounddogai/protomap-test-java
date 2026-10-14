package com.acme.finance.taxops.taxlot.tier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TaxLotAgreementWorkflows {
    private TaxLotAgreementWorkflows() {}

    public static TaxLotAgreementService newTaxLotAgreementService(TaxLotAgreementStore store, Clock clock, Registry flags) {
        return new TaxLotAgreementService(
                store,
                TaxLotAgreementRules.defaultTaxLotAgreementValidator(),
                clock,
                new ArrayList<>(),
                TaxLotAgreementEngines.defaultTaxLotAgreementEngine(flags));
    }
}
