package com.acme.finance.regreport.attestation.preference;

import java.util.List;

/** A rule a attestation summary must pass. Check returns its problems, or none. */
public interface AttestationSummaryRule {
    List<String> check(AttestationSummary item);
}
