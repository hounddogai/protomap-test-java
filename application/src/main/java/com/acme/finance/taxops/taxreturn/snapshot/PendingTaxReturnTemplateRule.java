package com.acme.finance.taxops.taxreturn.snapshot;

import java.util.List;

/** A rule a pending tax return template must pass. Check returns its problems, or none. */
public interface PendingTaxReturnTemplateRule {
    List<String> check(PendingTaxReturnTemplate item);
}
