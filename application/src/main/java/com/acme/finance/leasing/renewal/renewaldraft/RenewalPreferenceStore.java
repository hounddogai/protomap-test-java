package com.acme.finance.leasing.renewal.renewaldraft;

import java.util.List;
import java.util.Optional;

/** Keeps renewal preferences by code. */
public interface RenewalPreferenceStore {
    Optional<RenewalPreference> find(String code);

    void save(RenewalPreference item);

    boolean remove(String code);

    List<RenewalPreference> list();
}
