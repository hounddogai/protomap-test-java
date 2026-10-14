package com.acme.finance.credit.creditline.budget;

import java.util.List;

/** A rule a credit line agreement must pass. Check returns its problems, or none. */
public interface CreditLineAgreementRule {
    List<String> check(CreditLineAgreement item);
}
