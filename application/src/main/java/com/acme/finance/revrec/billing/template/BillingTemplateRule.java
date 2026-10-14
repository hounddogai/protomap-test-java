package com.acme.finance.revrec.billing.template;

import java.util.List;

/** A rule a billing template must pass. Check returns its problems, or none. */
public interface BillingTemplateRule {
    List<String> check(BillingTemplate item);
}
