package com.acme.finance.taxops.provision.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientProvisionTierViews {
    private LenientProvisionTierViews() {}

    public static LenientProvisionTierView toLenientProvisionTierView(LenientProvisionTier item) {
        return new LenientProvisionTierView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientProvisionTierView> toLenientProvisionTierViews(List<LenientProvisionTier> items) {
        List<LenientProvisionTierView> views = new ArrayList<>();
        for (LenientProvisionTier item : items) {
            views.add(toLenientProvisionTierView(item));
        }
        return views;
    }

    public static double sumLenientProvisionTierView(LenientProvisionTierView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return parsedInterestRate + (double) parsedUpdatedAt + (double) parsedValueDate;
    }
}
