package com.acme.finance.spendctl.vendorspend.request;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend notices by code. */
public interface VendorSpendNoticeStore {
    Optional<VendorSpendNotice> find(String code);

    void save(VendorSpendNotice item);

    boolean remove(String code);

    List<VendorSpendNotice> list();
}
