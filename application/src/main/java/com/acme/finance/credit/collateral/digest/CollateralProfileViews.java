package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralProfileViews {
    private CollateralProfileViews() {}

    public static CollateralProfileView toCollateralProfileView(CollateralProfile item) {
        return new CollateralProfileView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                Text.truncate(item.getSource(), 40),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralProfileView> toCollateralProfileViews(List<CollateralProfile> items) {
        List<CollateralProfileView> views = new ArrayList<>();
        for (CollateralProfile item : items) {
            views.add(toCollateralProfileView(item));
        }
        return views;
    }

    public static double sumCollateralProfileView(CollateralProfileView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedQuantity + parsedInterestRate + (double) parsedBookingDate;
    }
}
