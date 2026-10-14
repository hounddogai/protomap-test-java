package com.acme.finance.revrec.contract.score;

import java.util.List;

/** A rule a fallback contract notice must pass. Check returns its problems, or none. */
public interface FallbackContractNoticeRule {
    List<String> check(FallbackContractNotice item);
}
