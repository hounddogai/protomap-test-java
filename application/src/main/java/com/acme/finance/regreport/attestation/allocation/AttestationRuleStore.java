package com.acme.finance.regreport.attestation.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps attestation rules by code. */
public interface AttestationRuleStore {
    Optional<AttestationRule> find(String code);

    void save(AttestationRule item);

    boolean remove(String code);

    List<AttestationRule> list();
}
