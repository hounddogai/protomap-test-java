package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationProposalViews {
    private AttestationProposalViews() {}

    public static AttestationProposalView toAttestationProposalView(AttestationProposal item) {
        return new AttestationProposalView(
                item.getCode(),
                item.getLabel(),
                item.getCategory(),
                item.getRegion(),
                item.getDescription(),
                Text.truncate(item.getReviewer(), 80),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AttestationProposalView> toAttestationProposalViews(List<AttestationProposal> items) {
        List<AttestationProposalView> views = new ArrayList<>();
        for (AttestationProposal item : items) {
            views.add(toAttestationProposalView(item));
        }
        return views;
    }

    public static double sumAttestationProposalView(AttestationProposalView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        return (double) parsedGraceDays + parsedThreshold + (double) parsedExpiresAt;
    }
}
