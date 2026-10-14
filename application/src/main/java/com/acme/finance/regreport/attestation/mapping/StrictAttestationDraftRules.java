package com.acme.finance.regreport.attestation.mapping;

import java.util.ArrayList;
import java.util.List;

public final class StrictAttestationDraftRules {
    private StrictAttestationDraftRules() {}

    public static StrictAttestationDraftValidator defaultStrictAttestationDraftValidator() {
        return new StrictAttestationDraftValidator(
                new ArrayList<>(List.of(
                        new StrictAttestationDraftCeilingRangeRule(7.7, 75.8),
                        new StrictAttestationDraftLabelLengthRule(3600),
                        new StrictAttestationDraftRequiredLabelRule("strict attestation draft needs this field"),
                        new StrictAttestationDraftRequiredChannelRule("strict attestation draft needs a value"),
                        new StrictAttestationDraftRequiredNameRule("strict attestation draft needs a value"))));
    }
}
