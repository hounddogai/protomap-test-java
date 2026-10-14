package com.acme.finance.taxops.taxreturn.metric;

import java.util.List;

/** A rule a tax return digest must pass. Check returns its problems, or none. */
public interface TaxReturnDigestRule {
    List<String> check(TaxReturnDigest item);
}
