package com.acme.finance.revrec.schedule.defaultschedulenotice;

/** One step of the schedule ledger calculation. */
public interface ScheduleLedgerModifier {
    String describe();

    double adjust(ScheduleLedger item, double value);
}
