package com.acme.finance.investor.allocation.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationAgreementViews {
    private AllocationAgreementViews() {}

    public static AllocationAgreementView toAllocationAgreementView(AllocationAgreement item) {
        return new AllocationAgreementView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getBatchSize()),
                item.getUnit(),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getPriority()),
                item.getSegment(),
                Text.truncate(item.getChecksum(), 40),
                Integer.toString(item.getCreatedAt()),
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
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedBatchSize + parsedDiscount + (double) parsedPriority;
    }
}
