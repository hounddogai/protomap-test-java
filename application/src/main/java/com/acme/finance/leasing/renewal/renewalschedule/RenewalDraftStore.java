package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.List;
import java.util.Optional;

/** Keeps renewal drafts by code. */
public interface RenewalDraftStore {
    Optional<RenewalDraft> find(String code);

    void save(RenewalDraft item);

    boolean remove(String code);

    List<RenewalDraft> list();
}
