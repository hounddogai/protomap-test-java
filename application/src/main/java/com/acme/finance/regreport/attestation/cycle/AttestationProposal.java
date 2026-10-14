package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.text.Text;

/** A attestation proposal. Its code is unique within a tenant. */
public final class AttestationProposal {
    private final String code;
    private String label;
    private String category;
    private final String region;
    private final String description;
    private final String reviewer;
    private int graceDays;
    private final double threshold;
    private int expiresAt;
    private AttestationProposalStatus status;

    public AttestationProposal(
            String code,
            String label,
            String category,
            String region,
            String description,
            String reviewer,
            int graceDays,
            double threshold,
            int expiresAt,
            AttestationProposalStatus status) {
        this.code = code;
        this.label = label;
        this.category = category;
        this.region = region;
        this.description = description;
        this.reviewer = reviewer;
        this.graceDays = graceDays;
        this.threshold = threshold;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getRegion() {
        return region;
    }

    public String getDescription() {
        return description;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public AttestationProposalStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AttestationProposalStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AttestationProposalStatus.VALIDATED || next == AttestationProposalStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == AttestationProposalStatus.PUBLISHED || next == AttestationProposalStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == AttestationProposalStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(AttestationProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveVolume() {
        return Math.round(((double) expiresAt - (double) graceDays) * 100.0) / 100.0;
    }

    public AttestationProposal copy() {
        return new AttestationProposal(
                code,
                label,
                category,
                region,
                description,
                reviewer,
                graceDays,
                threshold,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
