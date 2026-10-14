package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.List;
import java.util.Optional;

/** Keeps primary vendor spend budgets by code. */
public interface PrimaryVendorSpendBudgetStore {
    Optional<PrimaryVendorSpendBudget> find(String code);

    void save(PrimaryVendorSpendBudget item);

    boolean remove(String code);

    List<PrimaryVendorSpendBudget> list();
}
