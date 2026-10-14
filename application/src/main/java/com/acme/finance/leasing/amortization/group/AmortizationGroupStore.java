package com.acme.finance.leasing.amortization.group;

import java.util.List;
import java.util.Optional;

/** Keeps amortization groups by code. */
public interface AmortizationGroupStore {
    Optional<AmortizationGroup> find(String code);

    void save(AmortizationGroup item);

    boolean remove(String code);

    List<AmortizationGroup> list();
}
