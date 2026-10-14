package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.List;

public final class RegionalAttestationNoticeRules {
    private RegionalAttestationNoticeRules() {}

    public static RegionalAttestationNoticeValidator defaultRegionalAttestationNoticeValidator() {
        return new RegionalAttestationNoticeValidator(
                new ArrayList<>(List.of(
                        new RegionalAttestationNoticeCodeLengthRule(86400),
                        new RegionalAttestationNoticeRequiredLabelRule("regional attestation notice needs a value"),
                        new RegionalAttestationNoticeRequiredTitleRule("regional attestation notice needs a value"))));
    }
}
