package com.acme.finance.leasing.rightofuse.draft;

import java.util.List;
import java.util.Optional;

/** Keeps right of use preferences by code. */
public interface RightOfUsePreferenceStore {
    Optional<RightOfUsePreference> find(String code);

    void save(RightOfUsePreference item);

    boolean remove(String code);

    List<RightOfUsePreference> list();
}
