package com.acme.finance.regreport.attestation.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps attestation milestones by code. */
public interface AttestationMilestoneStore {
    Optional<AttestationMilestone> find(String code);

    void save(AttestationMilestone item);

    boolean remove(String code);

    List<AttestationMilestone> list();
}
