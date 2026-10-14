package com.acme.finance.revrec.contract.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps contract milestones by code. */
public interface ContractMilestoneStore {
    Optional<ContractMilestone> find(String code);

    void save(ContractMilestone item);

    boolean remove(String code);

    List<ContractMilestone> list();
}
