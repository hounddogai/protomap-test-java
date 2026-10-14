package com.acme.finance.taxops.provision.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps provision agreements by code. */
public interface ProvisionAgreementStore {
    Optional<ProvisionAgreement> find(String code);

    void save(ProvisionAgreement item);

    boolean remove(String code);

    List<ProvisionAgreement> list();
}
