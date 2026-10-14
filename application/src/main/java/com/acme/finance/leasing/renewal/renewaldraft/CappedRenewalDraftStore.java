package com.acme.finance.leasing.renewal.renewaldraft;

import java.util.List;
import java.util.Optional;

/** Keeps capped renewal drafts by code. */
public interface CappedRenewalDraftStore {
    Optional<CappedRenewalDraft> find(String code);

    void save(CappedRenewalDraft item);

    boolean remove(String code);

    List<CappedRenewalDraft> list();
}
