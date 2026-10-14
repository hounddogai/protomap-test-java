package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ProvisionPreferenceWorkflows {
    private ProvisionPreferenceWorkflows() {}

    public static ProvisionPreferenceService newProvisionPreferenceService(ProvisionPreferenceStore store, Clock clock) {
        return new ProvisionPreferenceService(
                store,
                ProvisionPreferenceRules.defaultProvisionPreferenceValidator(),
                clock,
                new ArrayList<>());
    }
}
