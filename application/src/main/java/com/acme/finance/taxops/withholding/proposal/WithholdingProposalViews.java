package com.acme.finance.taxops.withholding.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingProposalViews {
    private WithholdingProposalViews() {}

    public static WithholdingProposalView toWithholdingProposalView(WithholdingProposal item) {
        return new WithholdingProposalView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getUnit(),
                item.getCountry(),
                item.getFiscalPeriod(),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingProposalView> toWithholdingProposalViews(List<WithholdingProposal> items) {
        List<WithholdingProposalView> views = new ArrayList<>();
        for (WithholdingProposal item : items) {
            views.add(toWithholdingProposalView(item));
        }
        return views;
    }

    public static double sumWithholdingProposalView(WithholdingProposalView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        return parsedExposure + parsedMaximum;
    }
}
