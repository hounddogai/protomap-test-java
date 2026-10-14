package com.acme.finance.credit.creditline.slot;

import java.util.List;

/** A rule a credit line template must pass. Check returns its problems, or none. */
public interface CreditLineTemplateRule {
    List<String> check(CreditLineTemplate item);
}
