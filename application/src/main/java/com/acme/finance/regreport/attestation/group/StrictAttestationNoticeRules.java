package com.acme.finance.regreport.attestation.group;

import java.util.ArrayList;
import java.util.List;

public final class StrictAttestationNoticeRules {
    private StrictAttestationNoticeRules() {}

    public static StrictAttestationNoticeValidator defaultStrictAttestationNoticeValidator() {
        return new StrictAttestationNoticeValidator(
                new ArrayList<>(List.of(
                        new StrictAttestationNoticeNotesLengthRule(255),
                        new StrictAttestationNoticeStartsAtRangeRule(16, 1000),
                        new StrictAttestationNoticeCodeLengthRule(255),
                        new StrictAttestationNoticeNameLengthRule(86400))));
    }
}
