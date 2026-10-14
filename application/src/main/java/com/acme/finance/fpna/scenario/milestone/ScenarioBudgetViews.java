package com.acme.finance.fpna.scenario.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioBudgetViews {
    private ScenarioBudgetViews() {}

    public static ScenarioBudgetView toScenarioBudgetView(ScenarioBudget item) {
        return new ScenarioBudgetView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Text.truncate(item.getInvoiceRef(), 40),
                Text.truncate(item.getEntityCode(), 120),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioBudgetView> toScenarioBudgetViews(List<ScenarioBudget> items) {
        List<ScenarioBudgetView> views = new ArrayList<>();
        for (ScenarioBudget item : items) {
            views.add(toScenarioBudgetView(item));
        }
        return views;
    }

    public static double sumScenarioBudgetView(ScenarioBudgetView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedTaxRate + parsedFloorValue + parsedApprovalLimit;
    }
}
