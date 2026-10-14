package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BankStatementReviewViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BankStatementReview item = BankStatementReviews.newBankStatementReview("code-800", "title-308");
        BankStatementReviewView view = BankStatementReviewViews.toBankStatementReviewView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BankStatementReviewViews.toBankStatementReviewViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
