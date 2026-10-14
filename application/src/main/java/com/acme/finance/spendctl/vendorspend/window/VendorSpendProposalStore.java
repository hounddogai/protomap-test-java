package com.acme.finance.spendctl.vendorspend.window;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend proposals by code. */
public interface VendorSpendProposalStore {
    Optional<VendorSpendProposal> find(String code);

    void save(VendorSpendProposal item);

    boolean remove(String code);

    List<VendorSpendProposal> list();
}
