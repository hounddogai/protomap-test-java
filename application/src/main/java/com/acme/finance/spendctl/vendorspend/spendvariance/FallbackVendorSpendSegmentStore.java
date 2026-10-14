package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.List;
import java.util.Optional;

/** Keeps fallback vendor spend segments by code. */
public interface FallbackVendorSpendSegmentStore {
    Optional<FallbackVendorSpendSegment> find(String code);

    void save(FallbackVendorSpendSegment item);

    boolean remove(String code);

    List<FallbackVendorSpendSegment> list();
}
