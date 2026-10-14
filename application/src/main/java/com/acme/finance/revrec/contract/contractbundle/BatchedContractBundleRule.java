package com.acme.finance.revrec.contract.contractbundle;

import java.util.List;

/** A rule a batched contract bundle must pass. Check returns its problems, or none. */
public interface BatchedContractBundleRule {
    List<String> check(BatchedContractBundle item);
}
