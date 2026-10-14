package com.acme.finance.leasing.amortization.draft;

import java.util.List;
import java.util.Optional;

/** Keeps amortization drafts by code. */
public interface AmortizationDraftStore {
    Optional<AmortizationDraft> find(String code);

    void save(AmortizationDraft item);

    boolean remove(String code);

    List<AmortizationDraft> list();
}
