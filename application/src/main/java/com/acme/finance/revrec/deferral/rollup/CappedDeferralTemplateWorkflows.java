package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CappedDeferralTemplateWorkflows {
    private CappedDeferralTemplateWorkflows() {}

    public static CappedDeferralTemplateWorkflow newCappedDeferralTemplateWorkflow(CappedDeferralTemplateStore store, Clock clock, Registry flags) {
        return new CappedDeferralTemplateWorkflow(
                store,
                CappedDeferralTemplateRules.defaultCappedDeferralTemplateValidator(),
                clock,
                new ArrayList<>(),
                CappedDeferralTemplateEngines.defaultCappedDeferralTemplateEngine(flags));
    }
}
