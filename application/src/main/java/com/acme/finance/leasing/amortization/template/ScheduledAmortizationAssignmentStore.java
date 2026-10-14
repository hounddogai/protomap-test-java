package com.acme.finance.leasing.amortization.template;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled amortization assignments by code. */
public interface ScheduledAmortizationAssignmentStore {
    Optional<ScheduledAmortizationAssignment> find(String code);

    void save(ScheduledAmortizationAssignment item);

    boolean remove(String code);

    List<ScheduledAmortizationAssignment> list();
}
