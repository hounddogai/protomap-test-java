package com.acme.finance.spendctl.vendorspend.exception;

import java.util.List;

/** A rule a vendor spend exception must pass. Check returns its problems, or none. */
public interface VendorSpendExceptionRule {
    List<String> check(VendorSpendException item);
}
