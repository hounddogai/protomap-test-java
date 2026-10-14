package com.acme.finance.spendctl.receipt.quota;

import java.util.List;

/** A rule a primary receipt manifest must pass. Check returns its problems, or none. */
public interface PrimaryReceiptManifestRule {
    List<String> check(PrimaryReceiptManifest item);
}
