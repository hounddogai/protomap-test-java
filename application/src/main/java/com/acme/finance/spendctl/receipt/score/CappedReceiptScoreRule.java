package com.acme.finance.spendctl.receipt.score;

import java.util.List;

/** A rule a capped receipt score must pass. Check returns its problems, or none. */
public interface CappedReceiptScoreRule {
    List<String> check(CappedReceiptScore item);
}
