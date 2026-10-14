package com.acme.finance.leasing.amortization.summary;

import java.util.List;
import java.util.Optional;

/** Keeps amortization policies by code. */
public interface AmortizationPolicyStore {
    Optional<AmortizationPolicy> find(String code);

    void save(AmortizationPolicy item);

    boolean remove(String code);

    List<AmortizationPolicy> list();
}
