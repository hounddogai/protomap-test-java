package com.acme.finance.cashmgmt.bankstatement.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps rolling bank statement reservations by code. */
public interface RollingBankStatementReservationStore {
    Optional<RollingBankStatementReservation> find(String code);

    void save(RollingBankStatementReservation item);

    boolean remove(String code);

    List<RollingBankStatementReservation> list();
}
