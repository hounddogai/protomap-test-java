package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.List;

/** A rule a cash position digest must pass. Check returns its problems, or none. */
public interface CashPositionDigestRule {
    List<String> check(CashPositionDigest item);
}
