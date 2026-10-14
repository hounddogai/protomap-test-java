package com.acme.finance.leasing.amortization.amortizationcycle;

import java.util.List;
import java.util.Optional;

/** Keeps amortization mappings by code. */
public interface AmortizationMappingStore {
    Optional<AmortizationMapping> find(String code);

    void save(AmortizationMapping item);

    boolean remove(String code);

    List<AmortizationMapping> list();
}
