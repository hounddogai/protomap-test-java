package com.acme.finance.fpna.allocation.agreement;

import java.util.List;

/** A rule a allocation agreement must pass. Check returns its problems, or none. */
public interface AllocationAgreementRule {
    List<String> check(AllocationAgreement item);
}
