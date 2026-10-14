package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackBankStatementOverrideWorkflows {
    private FallbackBankStatementOverrideWorkflows() {}

    public static FallbackBankStatementOverrideCoordinator newFallbackBankStatementOverrideCoordinator(FallbackBankStatementOverrideStore store, Clock clock, Registry flags) {
        return new FallbackBankStatementOverrideCoordinator(
                store,
                FallbackBankStatementOverrideRules.defaultFallbackBankStatementOverrideValidator(),
                clock,
                new ArrayList<>(),
                FallbackBankStatementOverrideEngines.defaultFallbackBankStatementOverrideEngine(flags));
    }
}
