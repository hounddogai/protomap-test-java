package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.List;

/** A rule a manual limit breach agreement must pass. Check returns its problems, or none. */
public interface ManualLimitBreachAgreementRule {
    List<String> check(ManualLimitBreachAgreement item);
}
