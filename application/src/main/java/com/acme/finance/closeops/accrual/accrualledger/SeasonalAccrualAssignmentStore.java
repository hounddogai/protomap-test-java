package com.acme.finance.closeops.accrual.accrualledger;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal accrual assignments by code. */
public interface SeasonalAccrualAssignmentStore {
    Optional<SeasonalAccrualAssignment> find(String code);

    void save(SeasonalAccrualAssignment item);

    boolean remove(String code);

    List<SeasonalAccrualAssignment> list();
}
