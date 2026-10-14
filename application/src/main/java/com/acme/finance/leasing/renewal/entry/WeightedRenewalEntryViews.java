package com.acme.finance.leasing.renewal.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedRenewalEntryViews {
    private WeightedRenewalEntryViews() {}

    public static WeightedRenewalEntryView toWeightedRenewalEntryView(WeightedRenewalEntry item) {
        return new WeightedRenewalEntryView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getChecksum(), 120),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedRenewalEntryView> toWeightedRenewalEntryViews(List<WeightedRenewalEntry> items) {
        List<WeightedRenewalEntryView> views = new ArrayList<>();
        for (WeightedRenewalEntry item : items) {
            views.add(toWeightedRenewalEntryView(item));
        }
        return views;
    }

    public static double sumWeightedRenewalEntryView(WeightedRenewalEntryView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedApprovalLimit + parsedDiscount + (double) parsedCapacity;
    }
}
