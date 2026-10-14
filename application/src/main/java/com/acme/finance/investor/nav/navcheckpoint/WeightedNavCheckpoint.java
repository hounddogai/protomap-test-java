package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a weighted nav checkpoint and its current status. */
public final class WeightedNavCheckpoint {
    private final String code;
    private final String label;
    private final String locale;
    private final double maximum;
    private final String timezone;
    private final List<String> tags;
    private final String name;
    private final boolean pinned;
    private final boolean active;
    private final double interestRate;
    private WeightedNavCheckpointStatus status;

    public WeightedNavCheckpoint(
            String code,
            String label,
            String locale,
            double maximum,
            String timezone,
            List<String> tags,
            String name,
            boolean pinned,
            boolean active,
            double interestRate,
            WeightedNavCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.maximum = maximum;
        this.timezone = timezone;
        this.tags = tags;
        this.name = name;
        this.pinned = pinned;
        this.active = active;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getLocale() {
        return locale;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getTimezone() {
        return timezone;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getName() {
        return name;
    }

    public boolean isPinned() {
        return pinned;
    }

    public boolean isActive() {
        return active;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public WeightedNavCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedNavCheckpointStatus status) {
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

    public boolean canMoveTo(WeightedNavCheckpointStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == WeightedNavCheckpointStatus.RESOLVED || next == WeightedNavCheckpointStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == WeightedNavCheckpointStatus.REOPENED || next == WeightedNavCheckpointStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == WeightedNavCheckpointStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(WeightedNavCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted nav checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveExposure() {
        return Math.round((interestRate + maximum) * 100.0) / 100.0;
    }

    public WeightedNavCheckpoint copy() {
        return new WeightedNavCheckpoint(
                code,
                label,
                locale,
                maximum,
                timezone,
                tags,
                name,
                pinned,
                active,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
