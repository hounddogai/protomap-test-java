package com.acme.finance.revrec.schedule.metric;

/** One step of the batched schedule ledger calculation. */
public interface BatchedScheduleLedgerFactor {
    String describe();

    double adjust(BatchedScheduleLedger item, double value);
}
