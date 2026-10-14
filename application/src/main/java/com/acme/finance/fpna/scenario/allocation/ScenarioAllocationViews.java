package com.acme.finance.fpna.scenario.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioAllocationViews {
    private ScenarioAllocationViews() {}

    public static ScenarioAllocationView toScenarioAllocationView(ScenarioAllocation item) {
        return new ScenarioAllocationView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getWindowDays()),
                item.getInvoiceRef(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioAllocationView> toScenarioAllocationViews(List<ScenarioAllocation> items) {
        List<ScenarioAllocationView> views = new ArrayList<>();
        for (ScenarioAllocation item : items) {
            views.add(toScenarioAllocationView(item));
        }
        return views;
    }

    public static double sumScenarioAllocationView(ScenarioAllocationView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedAmount + (double) parsedWindowDays + (double) parsedEndsAt;
    }
}
