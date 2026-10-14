package com.acme.finance.regreport.attestation.schedule;

import java.util.ArrayList;
import java.util.List;

public final class AttestationLedgerRules {
    private AttestationLedgerRules() {}

    public static AttestationLedgerValidator defaultAttestationLedgerValidator() {
        return new AttestationLedgerValidator(
                new ArrayList<>(List.of(
                        new AttestationLedgerActiveGuardRule(86400),
                        new AttestationLedgerCeilingRangeRule(9.2, 1780.0),
                        new AttestationLedgerUnitLengthRule(16),
                        new AttestationLedgerRequiredNameRule("attestation ledger needs this field"),
                        new AttestationLedgerRequiredCodeRule("attestation ledger needs a value"),
                        new AttestationLedgerExposureRangeRule(5.2, 3183.1))));
    }
}
