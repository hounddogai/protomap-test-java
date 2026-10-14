package com.acme.finance.regreport.attestation.allocation;

import java.util.List;

/** A rule a attestation allocation must pass. Check returns its problems, or none. */
public interface AttestationAllocationRule {
    List<String> check(AttestationAllocation item);
}
