package com.acme.finance.spendctl.spendlimit.claim;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit drafts by code. */
public interface SpendLimitDraftStore {
    Optional<SpendLimitDraft> find(String code);

    void save(SpendLimitDraft item);

    boolean remove(String code);

    List<SpendLimitDraft> list();
}
