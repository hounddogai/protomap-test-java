package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TaxLotAuditWorkflows {
    private TaxLotAuditWorkflows() {}

    public static TaxLotAuditDesk newTaxLotAuditDesk(TaxLotAuditStore store, Clock clock, Registry flags) {
        return new TaxLotAuditDesk(
                store,
                TaxLotAuditRules.defaultTaxLotAuditValidator(),
                clock,
                new ArrayList<>(),
                TaxLotAuditEngines.defaultTaxLotAuditEngine(flags));
    }
}
