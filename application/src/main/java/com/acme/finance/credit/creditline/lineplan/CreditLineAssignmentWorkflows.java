package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CreditLineAssignmentWorkflows {
    private CreditLineAssignmentWorkflows() {}

    public static CreditLineAssignmentDesk newCreditLineAssignmentDesk(CreditLineAssignmentStore store, Clock clock, Registry flags) {
        return new CreditLineAssignmentDesk(
                store,
                CreditLineAssignmentRules.defaultCreditLineAssignmentValidator(),
                clock,
                new ArrayList<>(),
                CreditLineAssignmentEngines.defaultCreditLineAssignmentEngine(flags));
    }
}
