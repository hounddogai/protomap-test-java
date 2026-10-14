package com.acme.finance.taxops.withholding.slot;

import java.util.List;

/** A rule a withholding agreement must pass. Check returns its problems, or none. */
public interface WithholdingAgreementRule {
    List<String> check(WithholdingAgreement item);
}
