package com.acme.finance.revrec.deferral.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps deferral drafts by code. */
public interface DeferralDraftStore {
    Optional<DeferralDraft> find(String code);

    void save(DeferralDraft item);

    boolean remove(String code);

    List<DeferralDraft> list();
}
