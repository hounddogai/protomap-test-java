package com.acme.finance.regreport.attestation.mapping;

import java.util.List;

/** A rule a attestation mapping must pass. Check returns its problems, or none. */
public interface AttestationMappingRule {
    List<String> check(AttestationMapping item);
}
