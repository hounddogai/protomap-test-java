package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredApprovalChainReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredApprovalChainReview item = TieredApprovalChainReviews.newTieredApprovalChainReview("code-551", "label-915");
        TieredApprovalChainReviewView view = TieredApprovalChainReviewViews.toTieredApprovalChainReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredApprovalChainReviewViews.toTieredApprovalChainReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
