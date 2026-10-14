package com.acme.finance.closeops.periodclose.closeallocation;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal period close allocations by code. */
public interface SeasonalPeriodCloseAllocationStore {
    Optional<SeasonalPeriodCloseAllocation> find(String code);

    void save(SeasonalPeriodCloseAllocation item);

    boolean remove(String code);

    List<SeasonalPeriodCloseAllocation> list();
}
