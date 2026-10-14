package com.acme.finance.investor.capitalcall.window;

import java.util.List;

/** A rule a tiered capital call digest must pass. Check returns its problems, or none. */
public interface TieredCapitalCallDigestRule {
    List<String> check(TieredCapitalCallDigest item);
}
