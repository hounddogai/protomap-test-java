package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedAllocationItemViews {
    private WeightedAllocationItemViews() {}

    public static WeightedAllocationItemView toWeightedAllocationItemView(WeightedAllocationItem item) {
        return new WeightedAllocationItemView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getQuantity()),
                item.getFiscalPeriod(),
                Text.truncate(item.getChecksum(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedAllocationItemView> toWeightedAllocationItemViews(List<WeightedAllocationItem> items) {
        List<WeightedAllocationItemView> views = new ArrayList<>();
        for (WeightedAllocationItem item : items) {
            views.add(toWeightedAllocationItemView(item));
        }
        return views;
    }

    public static double sumWeightedAllocationItemView(WeightedAllocationItemView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedBatchSize + parsedApprovalLimit + parsedFloorValue;
    }
}
