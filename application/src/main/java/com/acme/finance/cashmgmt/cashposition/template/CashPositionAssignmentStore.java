package com.acme.finance.cashmgmt.cashposition.template;

import java.util.List;
import java.util.Optional;

/** Keeps cash position assignments by code. */
public interface CashPositionAssignmentStore {
    Optional<CashPositionAssignment> find(String code);

    void save(CashPositionAssignment item);

    boolean remove(String code);

    List<CashPositionAssignment> list();
}
