package com.acme.finance.regreport.attestation.schedule;

import java.util.List;

/** A rule a attestation ledger must pass. Check returns its problems, or none. */
public interface AttestationLedgerRule {
    List<String> check(AttestationLedger item);
}
