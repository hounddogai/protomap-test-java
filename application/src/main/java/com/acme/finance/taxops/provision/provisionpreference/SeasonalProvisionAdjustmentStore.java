package com.acme.finance.taxops.provision.provisionpreference;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal provision adjustments by code. */
public interface SeasonalProvisionAdjustmentStore {
    Optional<SeasonalProvisionAdjustment> find(String code);

    void save(SeasonalProvisionAdjustment item);

    boolean remove(String code);

    List<SeasonalProvisionAdjustment> list();
}
