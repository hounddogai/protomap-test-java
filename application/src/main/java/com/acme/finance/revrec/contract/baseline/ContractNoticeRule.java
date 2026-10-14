package com.acme.finance.revrec.contract.baseline;

import java.util.List;

/** A rule a contract notice must pass. Check returns its problems, or none. */
public interface ContractNoticeRule {
    List<String> check(ContractNotice item);
}
