package com.acme.finance.revrec.contract.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractReviewViews {
    private ContractReviewViews() {}

    public static ContractReviewView toContractReviewView(ContractReview item) {
        return new ContractReviewView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getTenorDays()),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getOwnerId(),
                Integer.toString(item.getBookingDate()),
                Text.truncate(item.getSegment(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractReviewView> toContractReviewViews(List<ContractReview> items) {
        List<ContractReviewView> views = new ArrayList<>();
        for (ContractReview item : items) {
            views.add(toContractReviewView(item));
        }
        return views;
    }

    public static double sumContractReviewView(ContractReviewView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        return (double) parsedUpdatedAt + parsedThreshold + (double) parsedTenorDays;
    }
}
