package com.acme.finance.regreport.attestation.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps attestation mappings by code. */
public interface AttestationMappingStore {
    Optional<AttestationMapping> find(String code);

    void save(AttestationMapping item);

    boolean remove(String code);

    List<AttestationMapping> list();
}
