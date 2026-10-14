package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive commitment proposal and its current status. */
public final class AdaptiveCommitmentProposal {
    private String code;
    private String label;
    private final String phone;
    private final double ceiling;
    private int revision;
    private final boolean visible;
    private final double threshold;
    private String region;
    private AdaptiveCommitmentProposalStatus status;

    public AdaptiveCommitmentProposal(
            String code,
            String label,
            String phone,
            double ceiling,
            int revision,
            boolean visible,
            double threshold,
            String region,
            AdaptiveCommitmentProposalStatus status) {
        this.code = code;
        this.label = label;
        this.phone = phone;
        this.ceiling = ceiling;
        this.revision = revision;
        this.visible = visible;
        this.threshold = threshold;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getPhone() {
        return phone;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public AdaptiveCommitmentProposalStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveCommitmentProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveCommitmentProposalStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AdaptiveCommitmentProposalStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == AdaptiveCommitmentProposalStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveCommitmentProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive commitment proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedLoad() {
        return Math.round((double) revision * ceiling * 100.0) / 100.0;
    }

    public AdaptiveCommitmentProposal copy() {
        return new AdaptiveCommitmentProposal(
                code,
                label,
                phone,
                ceiling,
                revision,
                visible,
                threshold,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
