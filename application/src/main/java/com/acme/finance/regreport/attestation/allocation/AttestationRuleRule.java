package com.acme.finance.regreport.attestation.allocation;

import java.util.List;

/** A rule a attestation rule must pass. Check returns its problems, or none. */
public interface AttestationRuleRule {
    List<String> check(AttestationRule item);
}
