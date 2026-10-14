package com.acme.finance.taxops.provision.provisionprofile;

import java.util.List;
import java.util.Optional;

/** Keeps rolling provision agreements by code. */
public interface RollingProvisionAgreementStore {
    Optional<RollingProvisionAgreement> find(String code);

    void save(RollingProvisionAgreement item);

    boolean remove(String code);

    List<RollingProvisionAgreement> list();
}
