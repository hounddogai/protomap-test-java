package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import com.acme.finance.kit.text.Text;

/** The record of a legacy statutory return snapshot and its current status. */
public final class LegacyStatutoryReturnSnapshot {
    private String code;
    private String label;
    private final int valueDate;
    private final double rate;
    private final String reviewer;
    private final double budget;
    private final double ratio;
    private final boolean visible;
    private int updatedAt;
    private final boolean active;
    private String locale;
    private LegacyStatutoryReturnSnapshotStatus status;

    public LegacyStatutoryReturnSnapshot(
            String code,
            String label,
            int valueDate,
            double rate,
            String reviewer,
            double budget,
            double ratio,
            boolean visible,
            int updatedAt,
            boolean active,
            String locale,
            LegacyStatutoryReturnSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.rate = rate;
        this.reviewer = reviewer;
        this.budget = budget;
        this.ratio = ratio;
        this.visible = visible;
        this.updatedAt = updatedAt;
        this.active = active;
        this.locale = locale;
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

    public int getValueDate() {
        return valueDate;
    }

    public double getRate() {
        return rate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getBudget() {
        return budget;
    }

    public double getRatio() {
        return ratio;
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

    public boolean isActive() {
        return active;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public LegacyStatutoryReturnSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyStatutoryReturnSnapshotStatus status) {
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

    public boolean canMoveTo(LegacyStatutoryReturnSnapshotStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == LegacyStatutoryReturnSnapshotStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                return next == LegacyStatutoryReturnSnapshotStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == LegacyStatutoryReturnSnapshotStatus.COMPLETED || next == LegacyStatutoryReturnSnapshotStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyStatutoryReturnSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy statutory return snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netVolume() {
        return Math.round((ratio + budget) * 100.0) / 100.0;
    }

    public LegacyStatutoryReturnSnapshot copy() {
        return new LegacyStatutoryReturnSnapshot(
                code,
                label,
                valueDate,
                rate,
                reviewer,
                budget,
                ratio,
                visible,
                updatedAt,
                active,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
