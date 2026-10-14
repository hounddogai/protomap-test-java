package com.acme.finance.investor.allocation.allocationwindow;

import java.util.List;

/** A rule a batched allocation agreement must pass. Check returns its problems, or none. */
public interface BatchedAllocationAgreementRule {
    List<String> check(BatchedAllocationAgreement item);
}
