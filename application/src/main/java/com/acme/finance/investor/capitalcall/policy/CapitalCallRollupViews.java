package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CapitalCallRollupViews {
    private CapitalCallRollupViews() {}

    public static CapitalCallRollupView toCapitalCallRollupView(CapitalCallRollup item) {
        return new CapitalCallRollupView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getGraceDays()),
                item.getInvoiceRef(),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CapitalCallRollupView> toCapitalCallRollupViews(List<CapitalCallRollup> items) {
        List<CapitalCallRollupView> views = new ArrayList<>();
        for (CapitalCallRollup item : items) {
            views.add(toCapitalCallRollupView(item));
        }
        return views;
    }

    public static double sumCapitalCallRollupView(CapitalCallRollupView view) {
        int parsedCapacity = Integer.parseInt(view.capacityText());
        double parsedRatio = Double.parseDouble(view.ratioText());
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedCapacity + parsedRatio + (double) parsedVersion;
    }
}
