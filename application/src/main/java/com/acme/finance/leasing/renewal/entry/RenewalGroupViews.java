package com.acme.finance.leasing.renewal.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalGroupViews {
    private RenewalGroupViews() {}

    public static RenewalGroupView toRenewalGroupView(RenewalGroup item) {
        return new RenewalGroupView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getLedgerCode(), 80),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalGroupView> toRenewalGroupViews(List<RenewalGroup> items) {
        List<RenewalGroupView> views = new ArrayList<>();
        for (RenewalGroup item : items) {
            views.add(toRenewalGroupView(item));
        }
        return views;
    }

    public static double sumRenewalGroupView(RenewalGroupView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return parsedFloorValue + parsedApprovalLimit + (double) parsedGraceDays;
    }
}
