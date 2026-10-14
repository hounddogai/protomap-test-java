package com.acme.finance.revrec.contract.variance;

import java.util.List;

/** A rule a contract variance must pass. Check returns its problems, or none. */
public interface ContractVarianceRule {
    List<String> check(ContractVariance item);
}
