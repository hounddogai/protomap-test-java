package com.acme.finance.leasing.amortization.template;

import java.util.List;

/** A rule a manual amortization profile must pass. Check returns its problems, or none. */
public interface ManualAmortizationProfileRule {
    List<String> check(ManualAmortizationProfile item);
}
