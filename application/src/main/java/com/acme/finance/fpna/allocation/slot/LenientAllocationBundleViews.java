package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientAllocationBundleViews {
    private LenientAllocationBundleViews() {}

    public static LenientAllocationBundleView toLenientAllocationBundleView(LenientAllocationBundle item) {
        return new LenientAllocationBundleView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getValueDate()),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientAllocationBundleView> toLenientAllocationBundleViews(List<LenientAllocationBundle> items) {
        List<LenientAllocationBundleView> views = new ArrayList<>();
        for (LenientAllocationBundle item : items) {
            views.add(toLenientAllocationBundleView(item));
        }
        return views;
    }

    public static double sumLenientAllocationBundleView(LenientAllocationBundleView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedDiscount = Double.parseDouble(view.discountText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedEndsAt + parsedDiscount + parsedTaxRate;
    }
}
