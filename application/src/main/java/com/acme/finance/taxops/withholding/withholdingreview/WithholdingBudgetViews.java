package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingBudgetViews {
    private WithholdingBudgetViews() {}

    public static WithholdingBudgetView toWithholdingBudgetView(WithholdingBudget item) {
        return new WithholdingBudgetView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                item.getOwnerId(),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getSegment(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingBudgetView> toWithholdingBudgetViews(List<WithholdingBudget> items) {
        List<WithholdingBudgetView> views = new ArrayList<>();
        for (WithholdingBudget item : items) {
            views.add(toWithholdingBudgetView(item));
        }
        return views;
    }

    public static double sumWithholdingBudgetView(WithholdingBudgetView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedFloorValue + (double) parsedQuantity;
    }
}
