package com.acme.finance.credit.creditline.target;

import java.util.List;

/** A rule a fallback credit line agreement must pass. Check returns its problems, or none. */
public interface FallbackCreditLineAgreementRule {
    List<String> check(FallbackCreditLineAgreement item);
}
