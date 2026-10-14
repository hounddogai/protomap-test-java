package com.acme.finance.revrec.billing.billingsegment;

import java.util.List;
import java.util.Optional;

/** Keeps primary billing drafts by code. */
public interface PrimaryBillingDraftStore {
    Optional<PrimaryBillingDraft> find(String code);

    void save(PrimaryBillingDraft item);

    boolean remove(String code);

    List<PrimaryBillingDraft> list();
}
