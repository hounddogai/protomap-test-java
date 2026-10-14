package com.acme.finance.investor.allocation.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationForecastViews {
    private AllocationForecastViews() {}

    public static AllocationForecastView toAllocationForecastView(AllocationForecast item) {
        return new AllocationForecastView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                Integer.toString(item.getCapacity()),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationForecastView> toAllocationForecastViews(List<AllocationForecast> items) {
        List<AllocationForecastView> views = new ArrayList<>();
        for (AllocationForecast item : items) {
            views.add(toAllocationForecastView(item));
        }
        return views;
    }

    public static double sumAllocationForecastView(AllocationForecastView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedCapacity + parsedBudget + parsedThreshold;
    }
}
