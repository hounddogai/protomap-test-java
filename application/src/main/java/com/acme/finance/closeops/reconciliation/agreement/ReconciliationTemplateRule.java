package com.acme.finance.closeops.reconciliation.agreement;

import java.util.List;

/** A rule a reconciliation template must pass. Check returns its problems, or none. */
public interface ReconciliationTemplateRule {
    List<String> check(ReconciliationTemplate item);
}
