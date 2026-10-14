package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.List;
import java.util.Optional;

/** Keeps amortization windows by code. */
public interface AmortizationWindowStore {
    Optional<AmortizationWindow> find(String code);

    void save(AmortizationWindow item);

    boolean remove(String code);

    List<AmortizationWindow> list();
}
