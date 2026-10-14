package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingAllocationForecastViews {
    private PendingAllocationForecastViews() {}

    public static PendingAllocationForecastView toPendingAllocationForecastView(PendingAllocationForecast item) {
        return new PendingAllocationForecastView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getStartsAt()),
                Text.truncate(item.getLedgerCode(), 64),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getOwnerId(),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingAllocationForecastView> toPendingAllocationForecastViews(List<PendingAllocationForecast> items) {
        List<PendingAllocationForecastView> views = new ArrayList<>();
        for (PendingAllocationForecast item : items) {
            views.add(toPendingAllocationForecastView(item));
        }
        return views;
    }

    public static double sumPendingAllocationForecastView(PendingAllocationForecastView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return parsedRate + (double) parsedUpdatedAt + (double) parsedStartsAt;
    }
}
