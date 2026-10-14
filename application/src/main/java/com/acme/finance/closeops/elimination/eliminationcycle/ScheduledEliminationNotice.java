package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.text.Text;

/** A scheduled elimination notice as the elimination team keeps it. */
public final class ScheduledEliminationNotice {
    private final String code;
    private final String label;
    private final String costCenter;
    private final String country;
    private final double weight;
    private final int quantity;
    private final String timezone;
    private final String reviewer;
    private final double maximum;
    private final boolean visible;
    private final boolean archived;
    private ScheduledEliminationNoticeStatus status;

    public ScheduledEliminationNotice(
            String code,
            String label,
            String costCenter,
            String country,
            double weight,
            int quantity,
            String timezone,
            String reviewer,
            double maximum,
            boolean visible,
            boolean archived,
            ScheduledEliminationNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.country = country;
        this.weight = weight;
        this.quantity = quantity;
        this.timezone = timezone;
        this.reviewer = reviewer;
        this.maximum = maximum;
        this.visible = visible;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getCountry() {
        return country;
    }

    public double getWeight() {
        return weight;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isVisible() {
        return visible;
    }

    public boolean isArchived() {
        return archived;
    }

    public ScheduledEliminationNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledEliminationNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledEliminationNoticeStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ScheduledEliminationNoticeStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ScheduledEliminationNoticeStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledEliminationNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled elimination notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netLoad() {
        return Math.round((weight - maximum) * 100.0) / 100.0;
    }

    public ScheduledEliminationNotice copy() {
        return new ScheduledEliminationNotice(
                code,
                label,
                costCenter,
                country,
                weight,
                quantity,
                timezone,
                reviewer,
                maximum,
                visible,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
