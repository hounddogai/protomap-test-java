package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.List;

/** A rule a amortization template must pass. Check returns its problems, or none. */
public interface AmortizationTemplateRule {
    List<String> check(AmortizationTemplate item);
}
