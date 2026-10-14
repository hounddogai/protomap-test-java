package com.acme.finance.fpna.planversion.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionWindowViews {
    private PlanVersionWindowViews() {}

    public static PlanVersionWindowView toPlanVersionWindowView(PlanVersionWindow item) {
        return new PlanVersionWindowView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                item.getUnit(),
                item.getCountry(),
                item.getOwnerId(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionWindowView> toPlanVersionWindowViews(List<PlanVersionWindow> items) {
        List<PlanVersionWindowView> views = new ArrayList<>();
        for (PlanVersionWindow item : items) {
            views.add(toPlanVersionWindowView(item));
        }
        return views;
    }

    public static double sumPlanVersionWindowView(PlanVersionWindowView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
