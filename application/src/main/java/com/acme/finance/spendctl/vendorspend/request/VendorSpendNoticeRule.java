package com.acme.finance.spendctl.vendorspend.request;

import java.util.List;

/** A rule a vendor spend notice must pass. Check returns its problems, or none. */
public interface VendorSpendNoticeRule {
    List<String> check(VendorSpendNotice item);
}
