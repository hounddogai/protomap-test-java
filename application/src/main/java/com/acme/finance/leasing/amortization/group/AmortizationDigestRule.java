package com.acme.finance.leasing.amortization.group;

import java.util.List;

/** A rule a amortization digest must pass. Check returns its problems, or none. */
public interface AmortizationDigestRule {
    List<String> check(AmortizationDigest item);
}
