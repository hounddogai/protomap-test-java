package com.acme.finance.revrec.contract.contractagreement;

import java.util.List;

/** A rule a contract metric must pass. Check returns its problems, or none. */
public interface ContractMetricRule {
    List<String> check(ContractMetric item);
}
