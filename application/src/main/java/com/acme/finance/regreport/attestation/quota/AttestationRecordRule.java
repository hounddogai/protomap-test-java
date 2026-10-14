package com.acme.finance.regreport.attestation.quota;

import java.util.List;

/** A rule a attestation record must pass. Check returns its problems, or none. */
public interface AttestationRecordRule {
    List<String> check(AttestationRecord item);
}
