package com.acme.finance.credit.creditline.slot;

import java.util.List;

/** A rule a pending credit line agreement must pass. Check returns its problems, or none. */
public interface PendingCreditLineAgreementRule {
    List<String> check(PendingCreditLineAgreement item);
}
