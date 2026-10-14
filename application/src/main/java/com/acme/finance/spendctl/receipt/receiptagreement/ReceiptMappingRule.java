package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.List;

/** A rule a receipt mapping must pass. Check returns its problems, or none. */
public interface ReceiptMappingRule {
    List<String> check(ReceiptMapping item);
}
