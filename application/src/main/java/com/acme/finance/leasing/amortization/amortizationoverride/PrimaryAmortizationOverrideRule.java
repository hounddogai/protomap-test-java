package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.List;

/** A rule a primary amortization override must pass. Check returns its problems, or none. */
public interface PrimaryAmortizationOverrideRule {
    List<String> check(PrimaryAmortizationOverride item);
}
