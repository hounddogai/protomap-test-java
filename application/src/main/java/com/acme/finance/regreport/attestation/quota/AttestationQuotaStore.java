package com.acme.finance.regreport.attestation.quota;

import java.util.List;
import java.util.Optional;

/** Keeps attestation quotas by code. */
public interface AttestationQuotaStore {
    Optional<AttestationQuota> find(String code);

    void save(AttestationQuota item);

    boolean remove(String code);

    List<AttestationQuota> list();
}
