package com.acme.finance.cashmgmt.bankstatement.rollup;

/** One step of the bank statement reservation calculation. */
public interface BankStatementReservationFactor {
    String describe();

    double adjust(BankStatementReservation item, double value);
}
