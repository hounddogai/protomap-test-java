package com.acme.finance.investor.allocation.estimate;

import java.util.List;

/** A rule a allocation agreement must pass. Check returns its problems, or none. */
public interface AllocationAgreementRule {
    List<String> check(AllocationAgreement item);
}
