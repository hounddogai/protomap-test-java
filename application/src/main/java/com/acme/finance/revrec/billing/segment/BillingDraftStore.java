package com.acme.finance.revrec.billing.segment;

import java.util.List;
import java.util.Optional;

/** Keeps billing drafts by code. */
public interface BillingDraftStore {
    Optional<BillingDraft> find(String code);

    void save(BillingDraft item);

    boolean remove(String code);

    List<BillingDraft> list();
}
