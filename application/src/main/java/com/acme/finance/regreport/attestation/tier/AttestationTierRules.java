package com.acme.finance.regreport.attestation.tier;

import java.util.ArrayList;
import java.util.List;

public final class AttestationTierRules {
    private AttestationTierRules() {}

    public static AttestationTierValidator defaultAttestationTierValidator() {
        return new AttestationTierValidator(
                new ArrayList<>(List.of(
                        new AttestationTierRequiredTitleRule("attestation tier needs a value"),
                        new AttestationTierTitleLengthRule(1000),
                        new AttestationTierCostRangeRule(6.8, 556.3),
                        new AttestationTierCodeLengthRule(80))));
    }
}
