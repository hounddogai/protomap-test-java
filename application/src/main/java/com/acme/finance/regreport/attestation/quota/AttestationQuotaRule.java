package com.acme.finance.regreport.attestation.quota;

import java.util.List;

/** A rule a attestation quota must pass. Check returns its problems, or none. */
public interface AttestationQuotaRule {
    List<String> check(AttestationQuota item);
}
