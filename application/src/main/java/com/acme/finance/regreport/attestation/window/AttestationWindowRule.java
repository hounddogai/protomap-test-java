package com.acme.finance.regreport.attestation.window;

import java.util.List;

/** A rule a attestation window must pass. Check returns its problems, or none. */
public interface AttestationWindowRule {
    List<String> check(AttestationWindow item);
}
