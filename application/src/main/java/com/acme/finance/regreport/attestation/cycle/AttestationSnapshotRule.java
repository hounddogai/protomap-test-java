package com.acme.finance.regreport.attestation.cycle;

import java.util.List;

/** A rule a attestation snapshot must pass. Check returns its problems, or none. */
public interface AttestationSnapshotRule {
    List<String> check(AttestationSnapshot item);
}
