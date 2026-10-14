package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationRequestViews {
    private ConsolidationRequestViews() {}

    public static ConsolidationRequestView toConsolidationRequestView(ConsolidationRequest item) {
        return new ConsolidationRequestView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                Text.truncate(item.getLedgerCode(), 64),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationRequestView> toConsolidationRequestViews(List<ConsolidationRequest> items) {
        List<ConsolidationRequestView> views = new ArrayList<>();
        for (ConsolidationRequest item : items) {
            views.add(toConsolidationRequestView(item));
        }
        return views;
    }

    public static double sumConsolidationRequestView(ConsolidationRequestView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        double parsedCost = Double.parseDouble(view.cost());
        return (double) parsedQuantity + (double) parsedValueDate + parsedCost;
    }
}
