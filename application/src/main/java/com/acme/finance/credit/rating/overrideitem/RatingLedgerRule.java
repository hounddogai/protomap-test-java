package com.acme.finance.credit.rating.overrideitem;

import java.util.List;

/** A rule a rating ledger must pass. Check returns its problems, or none. */
public interface RatingLedgerRule {
    List<String> check(RatingLedger item);
}
