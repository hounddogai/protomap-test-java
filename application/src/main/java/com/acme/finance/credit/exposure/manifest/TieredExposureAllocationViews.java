package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredExposureAllocationViews {
    private TieredExposureAllocationViews() {}

    public static TieredExposureAllocationView toTieredExposureAllocationView(TieredExposureAllocation item) {
        return new TieredExposureAllocationView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getSegment(),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredExposureAllocationView> toTieredExposureAllocationViews(List<TieredExposureAllocation> items) {
        List<TieredExposureAllocationView> views = new ArrayList<>();
        for (TieredExposureAllocation item : items) {
            views.add(toTieredExposureAllocationView(item));
        }
        return views;
    }

    public static double sumTieredExposureAllocationView(TieredExposureAllocationView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedApprovalLimit + (double) parsedSequence + parsedWeight;
    }
}
