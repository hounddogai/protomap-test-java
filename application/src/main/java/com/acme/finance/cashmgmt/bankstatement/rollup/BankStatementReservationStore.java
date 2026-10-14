package com.acme.finance.cashmgmt.bankstatement.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement reservations by code. */
public interface BankStatementReservationStore {
    Optional<BankStatementReservation> find(String code);

    void save(BankStatementReservation item);

    boolean remove(String code);

    List<BankStatementReservation> list();
}
