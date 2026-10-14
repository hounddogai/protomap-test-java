package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DefaultTaxLotGroupWorkflows {
    private DefaultTaxLotGroupWorkflows() {}

    public static DefaultTaxLotGroupWorkflow newDefaultTaxLotGroupWorkflow(DefaultTaxLotGroupStore store, Clock clock, Registry flags) {
        return new DefaultTaxLotGroupWorkflow(
                store,
                DefaultTaxLotGroupRules.defaultDefaultTaxLotGroupValidator(),
                clock,
                new ArrayList<>(),
                DefaultTaxLotGroupEngines.defaultDefaultTaxLotGroupEngine(flags));
    }
}
