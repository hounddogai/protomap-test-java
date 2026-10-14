package com.acme.finance.spendctl.vendorspend.recorditem;

import java.util.List;

/** A rule a vendor spend record must pass. Check returns its problems, or none. */
public interface VendorSpendRecordRule {
    List<String> check(VendorSpendRecord item);
}
