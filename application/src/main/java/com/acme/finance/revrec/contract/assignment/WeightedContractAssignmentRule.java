package com.acme.finance.revrec.contract.assignment;

import java.util.List;

/** A rule a weighted contract assignment must pass. Check returns its problems, or none. */
public interface WeightedContractAssignmentRule {
    List<String> check(WeightedContractAssignment item);
}
