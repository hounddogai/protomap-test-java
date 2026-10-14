package com.acme.finance.taxops.provision.preference;

import java.util.List;
import java.util.Optional;

/** Keeps provision preferences by code. */
public interface ProvisionPreferenceStore {
    Optional<ProvisionPreference> find(String code);

    void save(ProvisionPreference item);

    boolean remove(String code);

    List<ProvisionPreference> list();
}
