package com.acme.finance.revrec.deferral.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps pending deferral drafts by code. */
public interface PendingDeferralDraftStore {
    Optional<PendingDeferralDraft> find(String code);

    void save(PendingDeferralDraft item);

    boolean remove(String code);

    List<PendingDeferralDraft> list();
}
