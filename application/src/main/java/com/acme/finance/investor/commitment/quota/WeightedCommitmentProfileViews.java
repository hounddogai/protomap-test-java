package com.acme.finance.investor.commitment.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedCommitmentProfileViews {
    private WeightedCommitmentProfileViews() {}

    public static WeightedCommitmentProfileView toWeightedCommitmentProfileView(WeightedCommitmentProfile item) {
        return new WeightedCommitmentProfileView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Text.truncate(item.getTimezone(), 80),
                item.getCostCenter(),
                Integer.toString(item.getCapacity()),
                item.getCurrency(),
                item.getGlAccount(),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedCommitmentProfileView> toWeightedCommitmentProfileViews(List<WeightedCommitmentProfile> items) {
        List<WeightedCommitmentProfileView> views = new ArrayList<>();
        for (WeightedCommitmentProfile item : items) {
            views.add(toWeightedCommitmentProfileView(item));
        }
        return views;
    }

    public static double sumWeightedCommitmentProfileView(WeightedCommitmentProfileView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        return parsedAmount + (double) parsedCapacity;
    }
}
