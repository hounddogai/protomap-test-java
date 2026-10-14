package com.acme.finance.revrec.contract.forecast;

import java.util.List;

/** A rule a contract milestone must pass. Check returns its problems, or none. */
public interface ContractMilestoneRule {
    List<String> check(ContractMilestone item);
}
