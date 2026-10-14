package com.acme.finance.investor.capitalcall.budget;

import java.util.List;

/** A rule a capital call digest must pass. Check returns its problems, or none. */
public interface CapitalCallDigestRule {
    List<String> check(CapitalCallDigest item);
}
