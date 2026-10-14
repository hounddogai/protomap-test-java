package com.acme.finance.spendctl.purchasecard.schedule;

import java.util.List;

/** A rule a purchase card mapping must pass. Check returns its problems, or none. */
public interface PurchaseCardMappingRule {
    List<String> check(PurchaseCardMapping item);
}
