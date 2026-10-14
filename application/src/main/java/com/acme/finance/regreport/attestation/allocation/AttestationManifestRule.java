package com.acme.finance.regreport.attestation.allocation;

import java.util.List;

/** A rule a attestation manifest must pass. Check returns its problems, or none. */
public interface AttestationManifestRule {
    List<String> check(AttestationManifest item);
}
