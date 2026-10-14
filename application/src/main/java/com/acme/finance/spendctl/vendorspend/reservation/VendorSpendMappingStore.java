package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend mappings by code. */
public interface VendorSpendMappingStore {
    Optional<VendorSpendMapping> find(String code);

    void save(VendorSpendMapping item);

    boolean remove(String code);

    List<VendorSpendMapping> list();
}
