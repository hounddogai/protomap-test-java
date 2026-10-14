package com.acme.finance.closeops.consolidation.consolidationrule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ConsolidationRecordWorkflows {
    private ConsolidationRecordWorkflows() {}

    public static ConsolidationRecordWorkflow newConsolidationRecordWorkflow(ConsolidationRecordStore store, Clock clock, Registry flags) {
        return new ConsolidationRecordWorkflow(
                store,
                ConsolidationRecordRules.defaultConsolidationRecordValidator(),
                clock,
                new ArrayList<>(),
                ConsolidationRecordEngines.defaultConsolidationRecordEngine(flags));
    }
}
