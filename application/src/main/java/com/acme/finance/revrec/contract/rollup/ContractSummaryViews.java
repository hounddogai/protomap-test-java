package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractSummaryViews {
    private ContractSummaryViews() {}

    public static ContractSummaryView toContractSummaryView(ContractSummary item) {
        return new ContractSummaryView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getOwnerId(),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractSummaryView> toContractSummaryViews(List<ContractSummary> items) {
        List<ContractSummaryView> views = new ArrayList<>();
        for (ContractSummary item : items) {
            views.add(toContractSummaryView(item));
        }
        return views;
    }

    public static double sumContractSummaryView(ContractSummaryView view) {
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return parsedFxRate + (double) parsedExpiresAt + (double) parsedStartsAt;
    }
}
