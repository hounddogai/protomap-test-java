package com.acme.finance.spendctl.vendorspend.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendAuditViews {
    private VendorSpendAuditViews() {}

    public static VendorSpendAuditView toVendorSpendAuditView(VendorSpendAudit item) {
        return new VendorSpendAuditView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getCostCenter(), 80),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getOwnerId(), 64),
                Integer.toString(item.getUpdatedAt()),
                item.getSummary(),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendAuditView> toVendorSpendAuditViews(List<VendorSpendAudit> items) {
        List<VendorSpendAuditView> views = new ArrayList<>();
        for (VendorSpendAudit item : items) {
            views.add(toVendorSpendAuditView(item));
        }
        return views;
    }

    public static double sumVendorSpendAuditView(VendorSpendAuditView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        return parsedWeight + (double) parsedUpdatedAt + (double) parsedDurationMinutes;
    }
}
