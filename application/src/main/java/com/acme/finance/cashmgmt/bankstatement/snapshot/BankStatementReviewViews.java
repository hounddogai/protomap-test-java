package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementReviewViews {
    private BankStatementReviewViews() {}

    public static BankStatementReviewView toBankStatementReviewView(BankStatementReview item) {
        return new BankStatementReviewView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getContactEmail(), 80),
                String.valueOf(item.isActive()),
                Text.truncate(item.getGlAccount(), 64),
                item.getLedgerCode(),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementReviewView> toBankStatementReviewViews(List<BankStatementReview> items) {
        List<BankStatementReviewView> views = new ArrayList<>();
        for (BankStatementReview item : items) {
            views.add(toBankStatementReviewView(item));
        }
        return views;
    }

    public static double sumBankStatementReviewView(BankStatementReviewView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedBudget + (double) parsedCapacity + parsedThreshold;
    }
}
