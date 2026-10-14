package com.acme.finance.spendctl.spendlimit.proposal;

/** One step of the spend limit ledger calculation. */
public interface SpendLimitLedgerFactor {
    String describe();

    double adjust(SpendLimitLedger item, double value);
}
