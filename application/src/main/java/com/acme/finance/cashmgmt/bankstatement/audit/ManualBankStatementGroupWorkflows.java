package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualBankStatementGroupWorkflows {
    private ManualBankStatementGroupWorkflows() {}

    public static ManualBankStatementGroupService newManualBankStatementGroupService(ManualBankStatementGroupStore store, Clock clock) {
        return new ManualBankStatementGroupService(
                store,
                ManualBankStatementGroupRules.defaultManualBankStatementGroupValidator(),
                clock,
                new ArrayList<>(),
                ManualBankStatementGroupEngines.defaultManualBankStatementGroupEngine());
    }
}
