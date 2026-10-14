package com.acme.finance.regreport.attestation.ledger;

import java.util.List;

/** A rule a legacy attestation preference must pass. Check returns its problems, or none. */
public interface LegacyAttestationPreferenceRule {
    List<String> check(LegacyAttestationPreference item);
}
