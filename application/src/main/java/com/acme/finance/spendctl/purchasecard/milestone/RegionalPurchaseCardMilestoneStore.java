package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps regional purchase card milestones by code. */
public interface RegionalPurchaseCardMilestoneStore {
    Optional<RegionalPurchaseCardMilestone> find(String code);

    void save(RegionalPurchaseCardMilestone item);

    boolean remove(String code);

    List<RegionalPurchaseCardMilestone> list();
}
