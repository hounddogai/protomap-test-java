package com.acme.finance.regreport.attestation.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps strict attestation quotas by code. */
public interface StrictAttestationQuotaStore {
    Optional<StrictAttestationQuota> find(String code);

    void save(StrictAttestationQuota item);

    boolean remove(String code);

    List<StrictAttestationQuota> list();
}
