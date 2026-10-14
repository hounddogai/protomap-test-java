package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CreditLineGroupWorkflows {
    private CreditLineGroupWorkflows() {}

    public static CreditLineGroupService newCreditLineGroupService(CreditLineGroupStore store, Clock clock) {
        return new CreditLineGroupService(
                store,
                CreditLineGroupRules.defaultCreditLineGroupValidator(),
                clock,
                new ArrayList<>());
    }
}
