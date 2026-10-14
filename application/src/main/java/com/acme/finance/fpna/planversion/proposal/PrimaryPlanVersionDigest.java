package com.acme.finance.fpna.planversion.proposal;

import com.acme.finance.kit.text.Text;

/** A primary plan version digest as the plan version team keeps it. */
public final class PrimaryPlanVersionDigest {
    private String code;
    private String label;
    private final boolean archived;
    private final boolean visible;
    private int updatedAt;
    private String glAccount;
    private final double ratio;
    private String reviewer;
    private final double discount;
    private final int endsAt;
    private PrimaryPlanVersionDigestStatus status;

    public PrimaryPlanVersionDigest(
            String code,
            String label,
            boolean archived,
            boolean visible,
            int updatedAt,
            String glAccount,
            double ratio,
            String reviewer,
            double discount,
            int endsAt,
            PrimaryPlanVersionDigestStatus status) {
        this.code = code;
        this.label = label;
        this.archived = archived;
        this.visible = visible;
        this.updatedAt = updatedAt;
        this.glAccount = glAccount;
        this.ratio = ratio;
        this.reviewer = reviewer;
        this.discount = discount;
        this.endsAt = endsAt;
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

    public boolean isArchived() {
        return archived;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public double getRatio() {
        return ratio;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getDiscount() {
        return discount;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public PrimaryPlanVersionDigestStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryPlanVersionDigestStatus status) {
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

    public boolean canMoveTo(PrimaryPlanVersionDigestStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PrimaryPlanVersionDigestStatus.SCHEDULED || next == PrimaryPlanVersionDigestStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == PrimaryPlanVersionDigestStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == PrimaryPlanVersionDigestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryPlanVersionDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary plan version digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveVolume() {
        return Math.round(discount * ratio * 100.0) / 100.0;
    }

    public PrimaryPlanVersionDigest copy() {
        return new PrimaryPlanVersionDigest(
                code,
                label,
                archived,
                visible,
                updatedAt,
                glAccount,
                ratio,
                reviewer,
                discount,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
