package com.acme.finance.leasing.renewal.draft;

import java.util.List;
import java.util.Optional;

/** Keeps regional renewal drafts by code. */
public interface RegionalRenewalDraftStore {
    Optional<RegionalRenewalDraft> find(String code);

    void save(RegionalRenewalDraft item);

    boolean remove(String code);

    List<RegionalRenewalDraft> list();
}
