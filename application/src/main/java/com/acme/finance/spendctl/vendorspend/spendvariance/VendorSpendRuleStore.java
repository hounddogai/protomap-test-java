package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend rules by code. */
public interface VendorSpendRuleStore {
    Optional<VendorSpendRule> find(String code);

    void save(VendorSpendRule item);

    boolean remove(String code);

    List<VendorSpendRule> list();
}
