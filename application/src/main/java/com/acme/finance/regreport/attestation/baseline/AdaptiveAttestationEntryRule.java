package com.acme.finance.regreport.attestation.baseline;

import java.util.List;

/** A rule a adaptive attestation entry must pass. Check returns its problems, or none. */
public interface AdaptiveAttestationEntryRule {
    List<String> check(AdaptiveAttestationEntry item);
}
