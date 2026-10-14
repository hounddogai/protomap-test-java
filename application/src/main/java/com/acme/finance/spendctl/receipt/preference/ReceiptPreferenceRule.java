package com.acme.finance.spendctl.receipt.preference;

import java.util.List;

/** A rule a receipt preference must pass. Check returns its problems, or none. */
public interface ReceiptPreferenceRule {
    List<String> check(ReceiptPreference item);
}
