package com.acme.finance.revrec.contract.bundle;

import java.util.List;

/** A rule a contract adjustment must pass. Check returns its problems, or none. */
public interface ContractAdjustmentRule {
    List<String> check(ContractAdjustment item);
}
