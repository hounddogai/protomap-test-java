package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.List;
import java.util.Optional;

/** Keeps default cash position assignments by code. */
public interface DefaultCashPositionAssignmentStore {
    Optional<DefaultCashPositionAssignment> find(String code);

    void save(DefaultCashPositionAssignment item);

    boolean remove(String code);

    List<DefaultCashPositionAssignment> list();
}
