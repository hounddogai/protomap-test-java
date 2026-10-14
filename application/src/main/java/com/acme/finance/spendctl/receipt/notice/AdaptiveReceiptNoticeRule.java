package com.acme.finance.spendctl.receipt.notice;

import java.util.List;

/** A rule a adaptive receipt notice must pass. Check returns its problems, or none. */
public interface AdaptiveReceiptNoticeRule {
    List<String> check(AdaptiveReceiptNotice item);
}
