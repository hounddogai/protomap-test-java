package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackPlanVersionAllocationViews {
    private FallbackPlanVersionAllocationViews() {}

    public static FallbackPlanVersionAllocationView toFallbackPlanVersionAllocationView(FallbackPlanVersionAllocation item) {
        return new FallbackPlanVersionAllocationView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 120),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackPlanVersionAllocationView> toFallbackPlanVersionAllocationViews(List<FallbackPlanVersionAllocation> items) {
        List<FallbackPlanVersionAllocationView> views = new ArrayList<>();
        for (FallbackPlanVersionAllocation item : items) {
            views.add(toFallbackPlanVersionAllocationView(item));
        }
        return views;
    }

    public static double sumFallbackPlanVersionAllocationView(FallbackPlanVersionAllocationView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedInterestRate + (double) parsedVersion;
    }
}
