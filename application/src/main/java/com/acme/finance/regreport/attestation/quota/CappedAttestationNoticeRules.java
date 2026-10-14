package com.acme.finance.regreport.attestation.quota;

import java.util.ArrayList;
import java.util.List;

public final class CappedAttestationNoticeRules {
    private CappedAttestationNoticeRules() {}

    public static CappedAttestationNoticeValidator defaultCappedAttestationNoticeValidator() {
        return new CappedAttestationNoticeValidator(
                new ArrayList<>(List.of(
                        new CappedAttestationNoticeCounterpartyLengthRule(120),
                        new CappedAttestationNoticeNameLengthRule(255),
                        new CappedAttestationNoticeCodeLengthRule(3600),
                        new CappedAttestationNoticeRequiredCounterpartyRule("capped attestation notice needs a value"),
                        new CappedAttestationNoticeEndsAtRangeRule(120, 120),
                        new CappedAttestationNoticeChecksumLengthRule(32))));
    }
}
