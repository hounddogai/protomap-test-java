package com.acme.finance.leasing.amortization.exception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LenientAmortizationSummaryWorkflows {
    private LenientAmortizationSummaryWorkflows() {}

    public static LenientAmortizationSummaryWorkflow newLenientAmortizationSummaryWorkflow(LenientAmortizationSummaryStore store, Clock clock, Registry flags) {
        return new LenientAmortizationSummaryWorkflow(
                store,
                LenientAmortizationSummaryRules.defaultLenientAmortizationSummaryValidator(),
                clock,
                new ArrayList<>(),
                LenientAmortizationSummaryEngines.defaultLenientAmortizationSummaryEngine(flags));
    }
}
