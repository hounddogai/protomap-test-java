package com.acme.finance.regreport.filing.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps filing preferences by code. */
public interface FilingPreferenceStore {
    Optional<FilingPreference> find(String code);

    void save(FilingPreference item);

    boolean remove(String code);

    List<FilingPreference> list();
}
