package com.acme.finance.regreport.attestation.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps attestation plans by code. */
public interface AttestationPlanStore {
    Optional<AttestationPlan> find(String code);

    void save(AttestationPlan item);

    boolean remove(String code);

    List<AttestationPlan> list();
}
