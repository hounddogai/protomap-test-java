package com.acme.finance.spendctl.vendorspend.ledger;

import java.util.List;

/** A rule a vendor spend ledger must pass. Check returns its problems, or none. */
public interface VendorSpendLedgerRule {
    List<String> check(VendorSpendLedger item);
}
