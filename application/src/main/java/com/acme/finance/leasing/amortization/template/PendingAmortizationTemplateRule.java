package com.acme.finance.leasing.amortization.template;

import java.util.List;

/** A rule a pending amortization template must pass. Check returns its problems, or none. */
public interface PendingAmortizationTemplateRule {
    List<String> check(PendingAmortizationTemplate item);
}
