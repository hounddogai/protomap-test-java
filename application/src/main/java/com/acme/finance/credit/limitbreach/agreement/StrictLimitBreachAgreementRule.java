package com.acme.finance.credit.limitbreach.agreement;

import java.util.List;

/** A rule a strict limit breach agreement must pass. Check returns its problems, or none. */
public interface StrictLimitBreachAgreementRule {
    List<String> check(StrictLimitBreachAgreement item);
}
