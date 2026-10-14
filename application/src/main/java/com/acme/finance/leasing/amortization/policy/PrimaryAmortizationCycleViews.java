package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryAmortizationCycleViews {
    private PrimaryAmortizationCycleViews() {}

    public static PrimaryAmortizationCycleView toPrimaryAmortizationCycleView(PrimaryAmortizationCycle item) {
        return new PrimaryAmortizationCycleView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getCostCenter(), 64),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryAmortizationCycleView> toPrimaryAmortizationCycleViews(List<PrimaryAmortizationCycle> items) {
        List<PrimaryAmortizationCycleView> views = new ArrayList<>();
        for (PrimaryAmortizationCycle item : items) {
            views.add(toPrimaryAmortizationCycleView(item));
        }
        return views;
    }

    public static double sumPrimaryAmortizationCycleView(PrimaryAmortizationCycleView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedVersion + (double) parsedWindowDays + parsedFloorValue;
    }
}
