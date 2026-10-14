package com.acme.finance.spendctl.vendorspend.variance;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend segments by code. */
public interface VendorSpendSegmentStore {
    Optional<VendorSpendSegment> find(String code);

    void save(VendorSpendSegment item);

    boolean remove(String code);

    List<VendorSpendSegment> list();
}
