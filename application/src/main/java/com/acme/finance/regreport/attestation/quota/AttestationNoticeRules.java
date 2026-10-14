package com.acme.finance.regreport.attestation.quota;

import java.util.ArrayList;
import java.util.List;

public final class AttestationNoticeRules {
    private AttestationNoticeRules() {}

    public static AttestationNoticeValidator defaultAttestationNoticeValidator() {
        return new AttestationNoticeValidator(
                new ArrayList<>(List.of(
                        new AttestationNoticeRequiredNameRule("attestation notice needs an entry"),
                        new AttestationNoticeCodeLengthRule(3600),
                        new AttestationNoticeRequiredCodeRule("attestation notice needs a value"),
                        new AttestationNoticeOwnerIdLengthRule(3600),
                        new AttestationNoticeExposureRangeRule(0.5, 2149.9),
                        new AttestationNoticeNameLengthRule(80))));
    }
}
