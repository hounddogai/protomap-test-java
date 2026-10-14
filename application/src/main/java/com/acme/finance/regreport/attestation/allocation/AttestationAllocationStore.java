package com.acme.finance.regreport.attestation.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps attestation allocations by code. */
public interface AttestationAllocationStore {
    Optional<AttestationAllocation> find(String code);

    void save(AttestationAllocation item);

    boolean remove(String code);

    List<AttestationAllocation> list();
}
