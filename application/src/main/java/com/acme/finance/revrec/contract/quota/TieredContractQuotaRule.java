package com.acme.finance.revrec.contract.quota;

import java.util.List;

/** A rule a tiered contract quota must pass. Check returns its problems, or none. */
public interface TieredContractQuotaRule {
    List<String> check(TieredContractQuota item);
}
