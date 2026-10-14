package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RegionalAttestationNoticeWorkflows {
    private RegionalAttestationNoticeWorkflows() {}

    public static RegionalAttestationNoticeCoordinator newRegionalAttestationNoticeCoordinator(RegionalAttestationNoticeStore store, Clock clock, Registry flags) {
        return new RegionalAttestationNoticeCoordinator(
                store,
                RegionalAttestationNoticeRules.defaultRegionalAttestationNoticeValidator(),
                clock,
                new ArrayList<>(),
                RegionalAttestationNoticeEngines.defaultRegionalAttestationNoticeEngine(flags));
    }
}
