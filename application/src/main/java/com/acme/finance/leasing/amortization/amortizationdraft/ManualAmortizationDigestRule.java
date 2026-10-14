package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.List;

/** A rule a manual amortization digest must pass. Check returns its problems, or none. */
public interface ManualAmortizationDigestRule {
    List<String> check(ManualAmortizationDigest item);
}
