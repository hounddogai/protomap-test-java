package com.acme.finance.taxops.taxlot.schedule;

import java.util.List;

/** A rule a tax lot ledger must pass. Check returns its problems, or none. */
public interface TaxLotLedgerRule {
    List<String> check(TaxLotLedger item);
}
