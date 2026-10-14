package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingRequestViews {
    private WithholdingRequestViews() {}

    public static WithholdingRequestView toWithholdingRequestView(WithholdingRequest item) {
        return new WithholdingRequestView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingRequestView> toWithholdingRequestViews(List<WithholdingRequest> items) {
        List<WithholdingRequestView> views = new ArrayList<>();
        for (WithholdingRequest item : items) {
            views.add(toWithholdingRequestView(item));
        }
        return views;
    }

    public static double sumWithholdingRequestView(WithholdingRequestView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedAmount + parsedFloorValue + (double) parsedLimit;
    }
}
