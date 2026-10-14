package com.acme.finance.revrec.contract.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ContractReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ContractReview item = ContractReviews.newContractReview("code-802", "name-351");
        ContractReviewView view = ContractReviewViews.toContractReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ContractReviewViews.toContractReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
