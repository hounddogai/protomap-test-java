package com.acme.finance.regreport.attestation.cycle;

import java.util.ArrayList;
import java.util.List;

public final class AttestationSnapshotRules {
    private AttestationSnapshotRules() {}

    public static AttestationSnapshotValidator defaultAttestationSnapshotValidator() {
        return new AttestationSnapshotValidator(
                new ArrayList<>(List.of(
                        new AttestationSnapshotRequiredCodeRule("attestation snapshot needs this field"),
                        new AttestationSnapshotMarginRangeRule(2.5, 4081.7),
                        new AttestationSnapshotContactEmailLengthRule(1000),
                        new AttestationSnapshotExposureRangeRule(1.7, 4775.0))));
    }
}
