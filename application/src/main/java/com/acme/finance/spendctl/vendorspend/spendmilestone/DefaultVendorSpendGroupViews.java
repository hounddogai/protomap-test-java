package com.acme.finance.spendctl.vendorspend.spendmilestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultVendorSpendGroupViews {
    private DefaultVendorSpendGroupViews() {}

    public static DefaultVendorSpendGroupView toDefaultVendorSpendGroupView(DefaultVendorSpendGroup item) {
        return new DefaultVendorSpendGroupView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getAttempts()),
                item.getInvoiceRef(),
                item.getSegment(),
                item.getDescription(),
                Text.truncate(item.getCurrency(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultVendorSpendGroupView> toDefaultVendorSpendGroupViews(List<DefaultVendorSpendGroup> items) {
        List<DefaultVendorSpendGroupView> views = new ArrayList<>();
        for (DefaultVendorSpendGroup item : items) {
            views.add(toDefaultVendorSpendGroupView(item));
        }
        return views;
    }

    public static double sumDefaultVendorSpendGroupView(DefaultVendorSpendGroupView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedGraceDays + parsedRatio + (double) parsedAttempts;
    }
}
