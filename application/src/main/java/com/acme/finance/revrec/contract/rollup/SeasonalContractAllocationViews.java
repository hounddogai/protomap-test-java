package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalContractAllocationViews {
    private SeasonalContractAllocationViews() {}

    public static SeasonalContractAllocationView toSeasonalContractAllocationView(SeasonalContractAllocation item) {
        return new SeasonalContractAllocationView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getStartsAt()),
                Text.truncate(item.getSegment(), 120),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getName(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalContractAllocationView> toSeasonalContractAllocationViews(List<SeasonalContractAllocation> items) {
        List<SeasonalContractAllocationView> views = new ArrayList<>();
        for (SeasonalContractAllocation item : items) {
            views.add(toSeasonalContractAllocationView(item));
        }
        return views;
    }

    public static double sumSeasonalContractAllocationView(SeasonalContractAllocationView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedVersion + (double) parsedStartsAt + parsedApprovalLimit;
    }
}
