package com.acme.finance.investor.capitalcall.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CapitalCallQuotaViews {
    private CapitalCallQuotaViews() {}

    public static CapitalCallQuotaView toCapitalCallQuotaView(CapitalCallQuota item) {
        return new CapitalCallQuotaView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getNotes(),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CapitalCallQuotaView> toCapitalCallQuotaViews(List<CapitalCallQuota> items) {
        List<CapitalCallQuotaView> views = new ArrayList<>();
        for (CapitalCallQuota item : items) {
            views.add(toCapitalCallQuotaView(item));
        }
        return views;
    }

    public static double sumCapitalCallQuotaView(CapitalCallQuotaView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedRatio = Double.parseDouble(view.ratio());
        return (double) parsedCreatedAt + parsedRatio;
    }
}
