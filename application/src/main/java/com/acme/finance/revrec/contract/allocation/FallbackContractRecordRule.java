package com.acme.finance.revrec.contract.allocation;

import java.util.List;

/** A rule a fallback contract record must pass. Check returns its problems, or none. */
public interface FallbackContractRecordRule {
    List<String> check(FallbackContractRecord item);
}
