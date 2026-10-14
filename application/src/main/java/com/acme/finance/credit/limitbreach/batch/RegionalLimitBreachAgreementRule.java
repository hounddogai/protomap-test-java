package com.acme.finance.credit.limitbreach.batch;

import java.util.List;

/** A rule a regional limit breach agreement must pass. Check returns its problems, or none. */
public interface RegionalLimitBreachAgreementRule {
    List<String> check(RegionalLimitBreachAgreement item);
}
