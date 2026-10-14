package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryTaxReturnProfileWorkflows {
    private PrimaryTaxReturnProfileWorkflows() {}

    public static PrimaryTaxReturnProfileService newPrimaryTaxReturnProfileService(PrimaryTaxReturnProfileStore store, Clock clock) {
        return new PrimaryTaxReturnProfileService(
                store,
                PrimaryTaxReturnProfileRules.defaultPrimaryTaxReturnProfileValidator(),
                clock,
                new ArrayList<>(),
                PrimaryTaxReturnProfileEngines.defaultPrimaryTaxReturnProfileEngine());
    }
}
