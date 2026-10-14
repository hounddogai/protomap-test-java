package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyValidationDigestWorkflows {
    private LegacyValidationDigestWorkflows() {}

    public static LegacyValidationDigestDesk newLegacyValidationDigestDesk(LegacyValidationDigestStore store, Clock clock, Registry flags) {
        return new LegacyValidationDigestDesk(
                store,
                LegacyValidationDigestRules.defaultLegacyValidationDigestValidator(),
                clock,
                new ArrayList<>(),
                LegacyValidationDigestEngines.defaultLegacyValidationDigestEngine(flags));
    }
}
