package com.acme.finance.spendctl.vendorspend.draft;

import java.util.List;

/** A rule a vendor spend draft must pass. Check returns its problems, or none. */
public interface VendorSpendDraftRule {
    List<String> check(VendorSpendDraft item);
}
