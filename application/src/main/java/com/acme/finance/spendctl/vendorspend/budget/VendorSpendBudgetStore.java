package com.acme.finance.spendctl.vendorspend.budget;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend budgets by code. */
public interface VendorSpendBudgetStore {
    Optional<VendorSpendBudget> find(String code);

    void save(VendorSpendBudget item);

    boolean remove(String code);

    List<VendorSpendBudget> list();
}
