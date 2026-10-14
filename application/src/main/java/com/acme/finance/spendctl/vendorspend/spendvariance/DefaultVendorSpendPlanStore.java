package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.List;
import java.util.Optional;

/** Keeps default vendor spend plans by code. */
public interface DefaultVendorSpendPlanStore {
    Optional<DefaultVendorSpendPlan> find(String code);

    void save(DefaultVendorSpendPlan item);

    boolean remove(String code);

    List<DefaultVendorSpendPlan> list();
}
