package com.acme.finance.regreport.submission.budget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SubmissionSlotWorkflows {
    private SubmissionSlotWorkflows() {}

    public static SubmissionSlotDesk newSubmissionSlotDesk(SubmissionSlotStore store, Clock clock, Registry flags) {
        return new SubmissionSlotDesk(
                store,
                SubmissionSlotRules.defaultSubmissionSlotValidator(),
                clock,
                new ArrayList<>(),
                SubmissionSlotEngines.defaultSubmissionSlotEngine(flags));
    }
}
