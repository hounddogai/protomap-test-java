package com.acme.finance.leasing.amortization.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps amortization milestones by code. */
public interface AmortizationMilestoneStore {
    Optional<AmortizationMilestone> find(String code);

    void save(AmortizationMilestone item);

    boolean remove(String code);

    List<AmortizationMilestone> list();
}
