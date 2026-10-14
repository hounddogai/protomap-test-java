package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryContractCycleViews {
    private PrimaryContractCycleViews() {}

    public static PrimaryContractCycleView toPrimaryContractCycleView(PrimaryContractCycle item) {
        return new PrimaryContractCycleView(
                item.getCode(),
                item.getTitle(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getCurrency(),
                item.getPhone(),
                item.getCounterparty(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryContractCycleView> toPrimaryContractCycleViews(List<PrimaryContractCycle> items) {
        List<PrimaryContractCycleView> views = new ArrayList<>();
        for (PrimaryContractCycle item : items) {
            views.add(toPrimaryContractCycleView(item));
        }
        return views;
    }

    public static double sumPrimaryContractCycleView(PrimaryContractCycleView view) {
        double parsedCost = Double.parseDouble(view.costText());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        return parsedCost + (double) parsedEndsAt;
    }
}
