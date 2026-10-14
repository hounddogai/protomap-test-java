package com.acme.finance.leasing.amortization.overrideitem;

import java.util.List;

/** A rule a amortization override must pass. Check returns its problems, or none. */
public interface AmortizationOverrideRule {
    List<String> check(AmortizationOverride item);
}
