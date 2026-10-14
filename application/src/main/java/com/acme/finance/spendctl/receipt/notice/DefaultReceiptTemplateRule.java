package com.acme.finance.spendctl.receipt.notice;

import java.util.List;

/** A rule a default receipt template must pass. Check returns its problems, or none. */
public interface DefaultReceiptTemplateRule {
    List<String> check(DefaultReceiptTemplate item);
}
