package com.acme.finance.revrec.contract.contractbundle;

import java.util.List;

/** A rule a batched contract profile must pass. Check returns its problems, or none. */
public interface BatchedContractProfileRule {
    List<String> check(BatchedContractProfile item);
}
