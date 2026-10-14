package com.acme.finance.revrec.contract.quota;

import java.util.List;

/** A rule a default contract group must pass. Check returns its problems, or none. */
public interface DefaultContractGroupRule {
    List<String> check(DefaultContractGroup item);
}
