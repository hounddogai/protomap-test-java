package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientConsolidationAllocationViews {
    private LenientConsolidationAllocationViews() {}

    public static LenientConsolidationAllocationView toLenientConsolidationAllocationView(LenientConsolidationAllocation item) {
        return new LenientConsolidationAllocationView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getGlAccount(), 40),
                Text.truncate(item.getChecksum(), 40),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientConsolidationAllocationView> toLenientConsolidationAllocationViews(List<LenientConsolidationAllocation> items) {
        List<LenientConsolidationAllocationView> views = new ArrayList<>();
        for (LenientConsolidationAllocation item : items) {
            views.add(toLenientConsolidationAllocationView(item));
        }
        return views;
    }

    public static double sumLenientConsolidationAllocationView(LenientConsolidationAllocationView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedTaxRate + (double) parsedUpdatedAt;
    }
}
