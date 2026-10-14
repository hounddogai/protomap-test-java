package com.acme.finance.revrec.contract.agreement;

import java.util.List;

/** A rule a contract segment must pass. Check returns its problems, or none. */
public interface ContractSegmentRule {
    List<String> check(ContractSegment item);
}
