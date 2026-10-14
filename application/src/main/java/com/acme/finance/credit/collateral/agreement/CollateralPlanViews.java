package com.acme.finance.credit.collateral.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralPlanViews {
    private CollateralPlanViews() {}

    public static CollateralPlanView toCollateralPlanView(CollateralPlan item) {
        return new CollateralPlanView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getChannel(), 80),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getBookingDate()),
                item.getDescription(),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralPlanView> toCollateralPlanViews(List<CollateralPlan> items) {
        List<CollateralPlanView> views = new ArrayList<>();
        for (CollateralPlan item : items) {
            views.add(toCollateralPlanView(item));
        }
        return views;
    }

    public static double sumCollateralPlanView(CollateralPlanView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        double parsedWeight = Double.parseDouble(view.weightText());
        return (double) parsedStartsAt + (double) parsedBookingDate + parsedWeight;
    }
}
