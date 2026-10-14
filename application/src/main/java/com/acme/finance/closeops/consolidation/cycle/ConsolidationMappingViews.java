package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationMappingViews {
    private ConsolidationMappingViews() {}

    public static ConsolidationMappingView toConsolidationMappingView(ConsolidationMapping item) {
        return new ConsolidationMappingView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationMappingView> toConsolidationMappingViews(List<ConsolidationMapping> items) {
        List<ConsolidationMappingView> views = new ArrayList<>();
        for (ConsolidationMapping item : items) {
            views.add(toConsolidationMappingView(item));
        }
        return views;
    }

    public static double sumConsolidationMappingView(ConsolidationMappingView view) {
        int parsedLimit = Integer.parseInt(view.limitText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedAmount = Double.parseDouble(view.amount());
        return (double) parsedLimit + (double) parsedQuantity + parsedAmount;
    }
}
