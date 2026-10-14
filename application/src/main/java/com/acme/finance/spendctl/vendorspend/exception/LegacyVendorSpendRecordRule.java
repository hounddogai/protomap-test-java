package com.acme.finance.spendctl.vendorspend.exception;

import java.util.List;

/** A rule a legacy vendor spend record must pass. Check returns its problems, or none. */
public interface LegacyVendorSpendRecordRule {
    List<String> check(LegacyVendorSpendRecord item);
}
