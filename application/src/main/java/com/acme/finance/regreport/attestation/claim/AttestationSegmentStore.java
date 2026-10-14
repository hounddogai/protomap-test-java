package com.acme.finance.regreport.attestation.claim;

import java.util.List;
import java.util.Optional;

/** Keeps attestation segments by code. */
public interface AttestationSegmentStore {
    Optional<AttestationSegment> find(String code);

    void save(AttestationSegment item);

    boolean remove(String code);

    List<AttestationSegment> list();
}
