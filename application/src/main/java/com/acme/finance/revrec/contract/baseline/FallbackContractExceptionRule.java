package com.acme.finance.revrec.contract.baseline;

import java.util.List;

/** A rule a fallback contract exception must pass. Check returns its problems, or none. */
public interface FallbackContractExceptionRule {
    List<String> check(FallbackContractException item);
}
