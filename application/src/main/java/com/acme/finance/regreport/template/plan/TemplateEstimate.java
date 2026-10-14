package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.text.Text;

/** One template estimate, with what the planners need to act on it. */
public final class TemplateEstimate {
    private String code;
    private String label;
    private final int batchSize;
    private final String notes;
    private final int durationMinutes;
    private final boolean approved;
    private String timezone;
    private final String name;
    private final String segment;
    private final int capacity;
    private TemplateEstimateStatus status;

    public TemplateEstimate(
            String code,
            String label,
            int batchSize,
            String notes,
            int durationMinutes,
            boolean approved,
            String timezone,
            String name,
            String segment,
            int capacity,
            TemplateEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.batchSize = batchSize;
        this.notes = notes;
        this.durationMinutes = durationMinutes;
        this.approved = approved;
        this.timezone = timezone;
        this.name = name;
        this.segment = segment;
        this.capacity = capacity;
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

    public int getBatchSize() {
        return batchSize;
    }

    public String getNotes() {
        return notes;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getName() {
        return name;
    }

    public String getSegment() {
        return segment;
    }

    public int getCapacity() {
        return capacity;
    }

    public TemplateEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateEstimateStatus status) {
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

    public boolean canMoveTo(TemplateEstimateStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == TemplateEstimateStatus.IN_PROGRESS;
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
                return next == TemplateEstimateStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(TemplateEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "template estimate", code);
    }

    public double projectedExposure() {
        return Math.round((double) durationMinutes * (double) batchSize * 100.0) / 100.0;
    }

    public TemplateEstimate copy() {
        return new TemplateEstimate(
                code,
                label,
                batchSize,
                notes,
                durationMinutes,
                approved,
                timezone,
                name,
                segment,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
