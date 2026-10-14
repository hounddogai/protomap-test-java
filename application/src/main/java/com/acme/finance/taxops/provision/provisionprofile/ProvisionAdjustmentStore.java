package com.acme.finance.taxops.provision.provisionprofile;

import java.util.List;
import java.util.Optional;

/** Keeps provision adjustments by code. */
public interface ProvisionAdjustmentStore {
    Optional<ProvisionAdjustment> find(String code);

    void save(ProvisionAdjustment item);

    boolean remove(String code);

    List<ProvisionAdjustment> list();
}
