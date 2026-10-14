package com.acme.finance.taxops.provision.provisionsummary;

import java.util.List;
import java.util.Optional;

/** Keeps default provision preferences by code. */
public interface DefaultProvisionPreferenceStore {
    Optional<DefaultProvisionPreference> find(String code);

    void save(DefaultProvisionPreference item);

    boolean remove(String code);

    List<DefaultProvisionPreference> list();
}
