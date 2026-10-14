package com.acme.finance.taxops.provision.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps fallback provision agreements by code. */
public interface FallbackProvisionAgreementStore {
    Optional<FallbackProvisionAgreement> find(String code);

    void save(FallbackProvisionAgreement item);

    boolean remove(String code);

    List<FallbackProvisionAgreement> list();
}
