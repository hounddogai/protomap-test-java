package com.acme.finance.leasing.amortization.draft;

import java.util.List;
import java.util.Optional;

/** Keeps amortization records by code. */
public interface AmortizationRecordStore {
    Optional<AmortizationRecord> find(String code);

    void save(AmortizationRecord item);

    boolean remove(String code);

    List<AmortizationRecord> list();
}
