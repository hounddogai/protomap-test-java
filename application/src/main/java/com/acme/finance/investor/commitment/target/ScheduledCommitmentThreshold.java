package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.text.Text;

/** A scheduled commitment threshold as the commitment team keeps it. */
public final class ScheduledCommitmentThreshold {
    private final String code;
    private final String label;
    private final int graceDays;
    private final int valueDate;
    private final int windowDays;
    private final String timezone;
    private final String description;
    private ScheduledCommitmentThresholdStatus status;

    public ScheduledCommitmentThreshold(
            String code,
            String label,
            int graceDays,
            int valueDate,
            int windowDays,
            String timezone,
            String description,
            ScheduledCommitmentThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.valueDate = valueDate;
        this.windowDays = windowDays;
        this.timezone = timezone;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getDescription() {
        return description;
    }

    public ScheduledCommitmentThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledCommitmentThresholdStatus status) {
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

    public boolean canMoveTo(ScheduledCommitmentThresholdStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == ScheduledCommitmentThresholdStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledCommitmentThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled commitment threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled commitment threshold", code);
    }

    public double weightedLoad() {
        return Math.round(((double) valueDate - (double) graceDays) * 100.0) / 100.0;
    }

    public ScheduledCommitmentThreshold copy() {
        return new ScheduledCommitmentThreshold(
                code,
                label,
                graceDays,
                valueDate,
                windowDays,
                timezone,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
