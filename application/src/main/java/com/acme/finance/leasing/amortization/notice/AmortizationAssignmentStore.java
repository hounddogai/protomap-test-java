package com.acme.finance.leasing.amortization.notice;

import java.util.List;
import java.util.Optional;

/** Keeps amortization assignments by code. */
public interface AmortizationAssignmentStore {
    Optional<AmortizationAssignment> find(String code);

    void save(AmortizationAssignment item);

    boolean remove(String code);

    List<AmortizationAssignment> list();
}
