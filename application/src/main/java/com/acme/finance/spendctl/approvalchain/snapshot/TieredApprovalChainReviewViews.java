package com.acme.finance.spendctl.approvalchain.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredApprovalChainReviewViews {
    private TieredApprovalChainReviewViews() {}

    public static TieredApprovalChainReviewView toTieredApprovalChainReviewView(TieredApprovalChainReview item) {
        return new TieredApprovalChainReviewView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getEntityCode(),
                Integer.toString(item.getSequence()),
                item.getCountry(),
                Integer.toString(item.getTenorDays()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredApprovalChainReviewView> toTieredApprovalChainReviewViews(List<TieredApprovalChainReview> items) {
        List<TieredApprovalChainReviewView> views = new ArrayList<>();
        for (TieredApprovalChainReview item : items) {
            views.add(toTieredApprovalChainReviewView(item));
        }
        return views;
    }

    public static double sumTieredApprovalChainReviewView(TieredApprovalChainReviewView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedCost = Double.parseDouble(view.costText());
        return parsedAmount + (double) parsedEndsAt + parsedCost;
    }
}
