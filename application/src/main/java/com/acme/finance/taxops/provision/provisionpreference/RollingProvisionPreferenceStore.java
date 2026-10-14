package com.acme.finance.taxops.provision.provisionpreference;

import java.util.List;
import java.util.Optional;

/** Keeps rolling provision preferences by code. */
public interface RollingProvisionPreferenceStore {
    Optional<RollingProvisionPreference> find(String code);

    void save(RollingProvisionPreference item);

    boolean remove(String code);

    List<RollingProvisionPreference> list();
}
