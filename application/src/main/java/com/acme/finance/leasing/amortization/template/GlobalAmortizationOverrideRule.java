package com.acme.finance.leasing.amortization.template;

import java.util.List;

/** A rule a global amortization override must pass. Check returns its problems, or none. */
public interface GlobalAmortizationOverrideRule {
    List<String> check(GlobalAmortizationOverride item);
}
