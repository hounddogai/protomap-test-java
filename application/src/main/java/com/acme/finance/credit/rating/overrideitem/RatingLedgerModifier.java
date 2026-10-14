package com.acme.finance.credit.rating.overrideitem;

/** One step of the rating ledger calculation. */
public interface RatingLedgerModifier {
    String describe();

    double adjust(RatingLedger item, double value);
}
