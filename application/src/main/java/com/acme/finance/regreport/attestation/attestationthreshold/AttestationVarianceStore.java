package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.List;
import java.util.Optional;

/** Keeps attestation variances by code. */
public interface AttestationVarianceStore {
    Optional<AttestationVariance> find(String code);

    void save(AttestationVariance item);

    boolean remove(String code);

    List<AttestationVariance> list();
}
