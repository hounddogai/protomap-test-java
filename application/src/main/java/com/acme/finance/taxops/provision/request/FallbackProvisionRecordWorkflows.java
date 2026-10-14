package com.acme.finance.taxops.provision.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackProvisionRecordWorkflows {
    private FallbackProvisionRecordWorkflows() {}

    public static FallbackProvisionRecordDesk newFallbackProvisionRecordDesk(FallbackProvisionRecordStore store, Clock clock) {
        return new FallbackProvisionRecordDesk(
                store,
                FallbackProvisionRecordRules.defaultFallbackProvisionRecordValidator(),
                clock,
                new ArrayList<>(),
                FallbackProvisionRecordEngines.defaultFallbackProvisionRecordEngine());
    }
}
