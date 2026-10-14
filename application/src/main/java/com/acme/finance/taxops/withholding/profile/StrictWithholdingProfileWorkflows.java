package com.acme.finance.taxops.withholding.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictWithholdingProfileWorkflows {
    private StrictWithholdingProfileWorkflows() {}

    public static StrictWithholdingProfileService newStrictWithholdingProfileService(StrictWithholdingProfileStore store, Clock clock) {
        return new StrictWithholdingProfileService(
                store,
                StrictWithholdingProfileRules.defaultStrictWithholdingProfileValidator(),
                clock,
                new ArrayList<>());
    }
}
