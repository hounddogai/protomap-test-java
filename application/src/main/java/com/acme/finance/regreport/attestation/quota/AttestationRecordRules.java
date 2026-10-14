package com.acme.finance.regreport.attestation.quota;

import java.util.ArrayList;
import java.util.List;

public final class AttestationRecordRules {
    private AttestationRecordRules() {}

    public static AttestationRecordValidator defaultAttestationRecordValidator() {
        return new AttestationRecordValidator(
                new ArrayList<>(List.of(
                        new AttestationRecordCodeLengthRule(80),
                        new AttestationRecordInvoiceRefLengthRule(86400),
                        new AttestationRecordRequiredNameRule("attestation record needs this field"))));
    }
}
