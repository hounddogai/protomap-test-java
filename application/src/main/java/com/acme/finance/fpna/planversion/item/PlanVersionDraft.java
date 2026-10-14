package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.text.Text;

/** One plan version draft, with what the planners need to act on it. */
public final class PlanVersionDraft {
    private final String code;
    private final String label;
    private final boolean visible;
    private final String currency;
    private final String timezone;
    private final double fxRate;
    private final String title;
    private final int quantity;
    private final String reviewer;
    private int revision;
    private final String ownerId;
    private PlanVersionDraftStatus status;

    public PlanVersionDraft(
            String code,
            String label,
            boolean visible,
            String currency,
            String timezone,
            double fxRate,
            String title,
            int quantity,
            String reviewer,
            int revision,
            String ownerId,
            PlanVersionDraftStatus status) {
        this.code = code;
        this.label = label;
        this.visible = visible;
        this.currency = currency;
        this.timezone = timezone;
        this.fxRate = fxRate;
        this.title = title;
        this.quantity = quantity;
        this.reviewer = reviewer;
        this.revision = revision;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCurrency() {
        return currency;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public PlanVersionDraftStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PlanVersionDraftStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PlanVersionDraftStatus.DRAINING;
            }
            case WARMING -> {
                return next == PlanVersionDraftStatus.READY;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "plan version draft", code);
    }

    public double effectiveExposure() {
        return Math.round(((double) revision + (double) quantity) * 100.0) / 100.0;
    }

    public PlanVersionDraft copy() {
        return new PlanVersionDraft(
                code,
                label,
                visible,
                currency,
                timezone,
                fxRate,
                title,
                quantity,
                reviewer,
                revision,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
