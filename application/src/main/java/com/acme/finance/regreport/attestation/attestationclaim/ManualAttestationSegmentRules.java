package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.List;

public final class ManualAttestationSegmentRules {
    private ManualAttestationSegmentRules() {}

    public static ManualAttestationSegmentValidator defaultManualAttestationSegmentValidator() {
        return new ManualAttestationSegmentValidator(
                new ArrayList<>(List.of(
                        new ManualAttestationSegmentAllowedReviewerRule(new ArrayList<>()),
                        new ManualAttestationSegmentTitleLengthRule(1000),
                        new ManualAttestationSegmentCodeLengthRule(64),
                        new ManualAttestationSegmentRequiredReviewerRule("manual attestation segment needs this field"),
                        new ManualAttestationSegmentReviewerLengthRule(255))));
    }
}
