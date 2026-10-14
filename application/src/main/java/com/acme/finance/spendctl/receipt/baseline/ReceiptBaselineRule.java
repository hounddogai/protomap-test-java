package com.acme.finance.spendctl.receipt.baseline;

import java.util.List;

/** A rule a receipt baseline must pass. Check returns its problems, or none. */
public interface ReceiptBaselineRule {
    List<String> check(ReceiptBaseline item);
}
