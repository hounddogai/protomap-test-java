package com.acme.finance.leasing.amortization.amortizationcycle;

import java.util.List;
import java.util.Optional;

/** Keeps amortization exceptions by code. */
public interface AmortizationExceptionStore {
    Optional<AmortizationException> find(String code);

    void save(AmortizationException item);

    boolean remove(String code);

    List<AmortizationException> list();
}
