package com.acme.finance.spendctl.vendorspend.review;

import java.util.List;

/** A rule a regional vendor spend ledger must pass. Check returns its problems, or none. */
public interface RegionalVendorSpendLedgerRule {
    List<String> check(RegionalVendorSpendLedger item);
}
