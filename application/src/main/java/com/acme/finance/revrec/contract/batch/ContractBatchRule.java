package com.acme.finance.revrec.contract.batch;

import java.util.List;

/** A rule a contract batch must pass. Check returns its problems, or none. */
public interface ContractBatchRule {
    List<String> check(ContractBatch item);
}
