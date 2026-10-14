package com.acme.finance.regreport.attestation.tier;

import java.util.List;

/** A rule a attestation tier must pass. Check returns its problems, or none. */
public interface AttestationTierRule {
    List<String> check(AttestationTier item);
}
