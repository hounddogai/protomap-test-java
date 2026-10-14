package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveBankStatementClaimViews {
    private AdaptiveBankStatementClaimViews() {}

    public static AdaptiveBankStatementClaimView toAdaptiveBankStatementClaimView(AdaptiveBankStatementClaim item) {
        return new AdaptiveBankStatementClaimView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getCounterparty(), 40),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveBankStatementClaimView> toAdaptiveBankStatementClaimViews(List<AdaptiveBankStatementClaim> items) {
        List<AdaptiveBankStatementClaimView> views = new ArrayList<>();
        for (AdaptiveBankStatementClaim item : items) {
            views.add(toAdaptiveBankStatementClaimView(item));
        }
        return views;
    }

    public static double sumAdaptiveBankStatementClaimView(AdaptiveBankStatementClaimView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        return parsedTaxRate + parsedFloorValue + (double) parsedCapacity;
    }
}
