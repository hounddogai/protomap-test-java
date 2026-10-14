package com.acme.finance.fpna.allocation.mapping;

import java.util.List;

/** A rule a regional allocation agreement must pass. Check returns its problems, or none. */
public interface RegionalAllocationAgreementRule {
    List<String> check(RegionalAllocationAgreement item);
}
