package com.acme.finance.fpna.allocation.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationAgreementViews {
    private AllocationAgreementViews() {}

    public static AllocationAgreementView toAllocationAgreementView(AllocationAgreement item) {
        return new AllocationAgreementView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationAgreementView> toAllocationAgreementViews(List<AllocationAgreement> items) {
        List<AllocationAgreementView> views = new ArrayList<>();
        for (AllocationAgreement item : items) {
            views.add(toAllocationAgreementView(item));
        }
        return views;
    }

    public static double sumAllocationAgreementView(AllocationAgreementView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedScore = Double.parseDouble(view.score());
        return (double) parsedCapacity + (double) parsedSequence + parsedScore;
    }
}
