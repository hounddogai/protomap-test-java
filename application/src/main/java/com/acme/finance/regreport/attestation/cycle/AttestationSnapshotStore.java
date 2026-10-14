package com.acme.finance.regreport.attestation.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps attestation snapshots by code. */
public interface AttestationSnapshotStore {
    Optional<AttestationSnapshot> find(String code);

    void save(AttestationSnapshot item);

    boolean remove(String code);

    List<AttestationSnapshot> list();
}
