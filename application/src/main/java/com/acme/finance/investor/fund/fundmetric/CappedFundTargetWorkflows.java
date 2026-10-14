package com.acme.finance.investor.fund.fundmetric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CappedFundTargetWorkflows {
    private CappedFundTargetWorkflows() {}

    public static CappedFundTargetWorkflow newCappedFundTargetWorkflow(CappedFundTargetStore store, Clock clock, Registry flags) {
        return new CappedFundTargetWorkflow(
                store,
                CappedFundTargetRules.defaultCappedFundTargetValidator(),
                clock,
                new ArrayList<>(),
                CappedFundTargetEngines.defaultCappedFundTargetEngine(flags));
    }
}
