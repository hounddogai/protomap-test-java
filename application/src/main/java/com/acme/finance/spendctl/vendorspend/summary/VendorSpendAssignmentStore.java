package com.acme.finance.spendctl.vendorspend.summary;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend assignments by code. */
public interface VendorSpendAssignmentStore {
    Optional<VendorSpendAssignment> find(String code);

    void save(VendorSpendAssignment item);

    boolean remove(String code);

    List<VendorSpendAssignment> list();
}
