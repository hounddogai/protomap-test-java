package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveCommitmentLedgerViews {
    private AdaptiveCommitmentLedgerViews() {}

    public static AdaptiveCommitmentLedgerView toAdaptiveCommitmentLedgerView(AdaptiveCommitmentLedger item) {
        return new AdaptiveCommitmentLedgerView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getNotes(), 120),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getFiscalPeriod(), 120),
                Text.truncate(item.getPhone(), 80),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveCommitmentLedgerView> toAdaptiveCommitmentLedgerViews(List<AdaptiveCommitmentLedger> items) {
        List<AdaptiveCommitmentLedgerView> views = new ArrayList<>();
        for (AdaptiveCommitmentLedger item : items) {
            views.add(toAdaptiveCommitmentLedgerView(item));
        }
        return views;
    }

    public static double sumAdaptiveCommitmentLedgerView(AdaptiveCommitmentLedgerView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        double parsedExposure = Double.parseDouble(view.exposure());
        return (double) parsedTenorDays + parsedExposure;
    }
}
