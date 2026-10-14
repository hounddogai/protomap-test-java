package com.acme.finance.revrec.contract.recorditem;

import java.util.List;

/** A rule a contract quota must pass. Check returns its problems, or none. */
public interface ContractQuotaRule {
    List<String> check(ContractQuota item);
}
