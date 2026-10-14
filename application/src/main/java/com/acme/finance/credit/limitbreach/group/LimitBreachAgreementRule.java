package com.acme.finance.credit.limitbreach.group;

import java.util.List;

/** A rule a limit breach agreement must pass. Check returns its problems, or none. */
public interface LimitBreachAgreementRule {
    List<String> check(LimitBreachAgreement item);
}
