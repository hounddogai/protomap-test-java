package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.List;

/** A rule a vendor spend mapping must pass. Check returns its problems, or none. */
public interface VendorSpendMappingRule {
    List<String> check(VendorSpendMapping item);
}
