package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationVarianceViews {
    private AllocationVarianceViews() {}

    public static AllocationVarianceView toAllocationVarianceView(AllocationVariance item) {
        return new AllocationVarianceView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                item.getLocale(),
                Text.truncate(item.getContactEmail(), 64),
                item.getLabel(),
                item.getFiscalPeriod(),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getCapacity()),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationVarianceView> toAllocationVarianceViews(List<AllocationVariance> items) {
        List<AllocationVarianceView> views = new ArrayList<>();
        for (AllocationVariance item : items) {
            views.add(toAllocationVarianceView(item));
        }
        return views;
    }

    public static double sumAllocationVarianceView(AllocationVarianceView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedApprovalLimit + parsedMinimum + (double) parsedCapacity;
    }
}
