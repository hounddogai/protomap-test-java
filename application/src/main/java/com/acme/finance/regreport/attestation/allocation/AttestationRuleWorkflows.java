package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AttestationRuleWorkflows {
    private AttestationRuleWorkflows() {}

    public static AttestationRuleService newAttestationRuleService(AttestationRuleStore store, Clock clock, Registry flags) {
        return new AttestationRuleService(
                store,
                AttestationRuleRules.defaultAttestationRuleValidator(),
                clock,
                new ArrayList<>(),
                AttestationRuleEngines.defaultAttestationRuleEngine(flags));
    }
}
