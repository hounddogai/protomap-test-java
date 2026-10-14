package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive purchase card milestones by code. */
public interface AdaptivePurchaseCardMilestoneStore {
    Optional<AdaptivePurchaseCardMilestone> find(String code);

    void save(AdaptivePurchaseCardMilestone item);

    boolean remove(String code);

    List<AdaptivePurchaseCardMilestone> list();
}
