package com.acme.finance.leasing.renewal.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalMappingViews {
    private RenewalMappingViews() {}

    public static RenewalMappingView toRenewalMappingView(RenewalMapping item) {
        return new RenewalMappingView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                item.getNotes(),
                Text.truncate(item.getLedgerCode(), 120),
                item.getCounterparty(),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getDescription(),
                Text.truncate(item.getChecksum(), 120),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalMappingView> toRenewalMappingViews(List<RenewalMapping> items) {
        List<RenewalMappingView> views = new ArrayList<>();
        for (RenewalMapping item : items) {
            views.add(toRenewalMappingView(item));
        }
        return views;
    }

    public static double sumRenewalMappingView(RenewalMappingView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedFxRate + parsedBudget;
    }
}
