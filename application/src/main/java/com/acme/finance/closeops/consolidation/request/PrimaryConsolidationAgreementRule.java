package com.acme.finance.closeops.consolidation.request;

import java.util.List;

/** A rule a primary consolidation agreement must pass. Check returns its problems, or none. */
public interface PrimaryConsolidationAgreementRule {
    List<String> check(PrimaryConsolidationAgreement item);
}
