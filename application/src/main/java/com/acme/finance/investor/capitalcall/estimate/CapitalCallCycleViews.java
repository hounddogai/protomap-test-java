package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CapitalCallCycleViews {
    private CapitalCallCycleViews() {}

    public static CapitalCallCycleView toCapitalCallCycleView(CapitalCallCycle item) {
        return new CapitalCallCycleView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 80),
                Text.truncate(item.getInvoiceRef(), 40),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CapitalCallCycleView> toCapitalCallCycleViews(List<CapitalCallCycle> items) {
        List<CapitalCallCycleView> views = new ArrayList<>();
        for (CapitalCallCycle item : items) {
            views.add(toCapitalCallCycleView(item));
        }
        return views;
    }

    public static double sumCapitalCallCycleView(CapitalCallCycleView view) {
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        return parsedThreshold;
    }
}
