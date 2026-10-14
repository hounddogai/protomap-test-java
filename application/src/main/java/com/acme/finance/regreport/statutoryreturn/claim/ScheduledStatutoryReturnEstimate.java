package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a scheduled statutory return estimate and its current status. */
public final class ScheduledStatutoryReturnEstimate {
    private final String code;
    private String title;
    private final List<String> tags;
    private final boolean archived;
    private final double floorValue;
    private final String label;
    private ScheduledStatutoryReturnEstimateStatus status;

    public ScheduledStatutoryReturnEstimate(
            String code,
            String title,
            List<String> tags,
            boolean archived,
            double floorValue,
            String label,
            ScheduledStatutoryReturnEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.tags = tags;
        this.archived = archived;
        this.floorValue = floorValue;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getLabel() {
        return label;
    }

    public ScheduledStatutoryReturnEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledStatutoryReturnEstimateStatus status) {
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

    public boolean canMoveTo(ScheduledStatutoryReturnEstimateStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == ScheduledStatutoryReturnEstimateStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledStatutoryReturnEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled statutory return estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled statutory return estimate", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return floorValue;
    }

    public ScheduledStatutoryReturnEstimate copy() {
        return new ScheduledStatutoryReturnEstimate(code, title, tags, archived, floorValue, label, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
