package com.acme.finance.taxops.nexus.estimate;

/** One step of the nexus ledger calculation. */
public interface NexusLedgerFactor {
    String describe();

    double adjust(NexusLedger item, double value);
}
