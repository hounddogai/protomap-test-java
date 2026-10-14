package com.acme.finance.leasing.rightofuse.request;

import java.util.List;
import java.util.Optional;

/** Keeps legacy right of use drafts by code. */
public interface LegacyRightOfUseDraftStore {
    Optional<LegacyRightOfUseDraft> find(String code);

    void save(LegacyRightOfUseDraft item);

    boolean remove(String code);

    List<LegacyRightOfUseDraft> list();
}
