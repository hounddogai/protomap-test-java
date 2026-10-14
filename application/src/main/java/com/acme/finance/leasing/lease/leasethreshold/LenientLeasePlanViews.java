package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientLeasePlanViews {
    private LenientLeasePlanViews() {}

    public static LenientLeasePlanView toLenientLeasePlanView(LenientLeasePlan item) {
        return new LenientLeasePlanView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getOwnerId(), 120),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Text.truncate(item.getSegment(), 80),
                Text.truncate(item.getCurrency(), 80),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientLeasePlanView> toLenientLeasePlanViews(List<LenientLeasePlan> items) {
        List<LenientLeasePlanView> views = new ArrayList<>();
        for (LenientLeasePlan item : items) {
            views.add(toLenientLeasePlanView(item));
        }
        return views;
    }

    public static double sumLenientLeasePlanView(LenientLeasePlanView view) {
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedCeiling + parsedFloorValue + parsedThreshold;
    }
}
