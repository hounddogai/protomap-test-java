package com.acme.finance.spendctl.vendorspend.draft;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend drafts by code. */
public interface VendorSpendDraftStore {
    Optional<VendorSpendDraft> find(String code);

    void save(VendorSpendDraft item);

    boolean remove(String code);

    List<VendorSpendDraft> list();
}
