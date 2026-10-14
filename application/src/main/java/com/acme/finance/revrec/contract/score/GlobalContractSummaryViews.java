package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalContractSummaryViews {
    private GlobalContractSummaryViews() {}

    public static GlobalContractSummaryView toGlobalContractSummaryView(GlobalContractSummary item) {
        return new GlobalContractSummaryView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                item.getCurrency(),
                Integer.toString(item.getUpdatedAt()),
                item.getPhone(),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getTimezone(), 120),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalContractSummaryView> toGlobalContractSummaryViews(List<GlobalContractSummary> items) {
        List<GlobalContractSummaryView> views = new ArrayList<>();
        for (GlobalContractSummary item : items) {
            views.add(toGlobalContractSummaryView(item));
        }
        return views;
    }

    public static double sumGlobalContractSummaryView(GlobalContractSummaryView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return (double) parsedUpdatedAt + (double) parsedPriority + parsedBudget;
    }
}
