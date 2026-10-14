package com.acme.finance.leasing.lease.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps lease drafts by code. */
public interface LeaseDraftStore {
    Optional<LeaseDraft> find(String code);

    void save(LeaseDraft item);

    boolean remove(String code);

    List<LeaseDraft> list();
}
