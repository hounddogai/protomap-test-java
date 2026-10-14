package com.acme.finance.taxops.provision.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionTierViews {
    private ProvisionTierViews() {}

    public static ProvisionTierView toProvisionTierView(ProvisionTier item) {
        return new ProvisionTierView(
                item.getCode(),
                item.getTitle(),
                item.getSummary(),
                Text.truncate(item.getSegment(), 64),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionTierView> toProvisionTierViews(List<ProvisionTier> items) {
        List<ProvisionTierView> views = new ArrayList<>();
        for (ProvisionTier item : items) {
            views.add(toProvisionTierView(item));
        }
        return views;
    }

    public static double sumProvisionTierView(ProvisionTierView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedApprovalLimit;
    }
}
