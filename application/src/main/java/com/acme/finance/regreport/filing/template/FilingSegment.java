package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.text.Text;

/** A filing segment. Its code is unique within a tenant. */
public final class FilingSegment {
    private final String code;
    private final String label;
    private final String category;
    private final int tenorDays;
    private final double threshold;
    private final String title;
    private final String unit;
    private final boolean approved;
    private final String name;
    private final String entityCode;
    private final String locale;
    private FilingSegmentStatus status;

    public FilingSegment(
            String code,
            String label,
            String category,
            int tenorDays,
            double threshold,
            String title,
            String unit,
            boolean approved,
            String name,
            String entityCode,
            String locale,
            FilingSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.category = category;
        this.tenorDays = tenorDays;
        this.threshold = threshold;
        this.title = title;
        this.unit = unit;
        this.approved = approved;
        this.name = name;
        this.entityCode = entityCode;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCategory() {
        return category;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getTitle() {
        return title;
    }

    public String getUnit() {
        return unit;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getName() {
        return name;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getLocale() {
        return locale;
    }

    public FilingSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(FilingSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingSegmentStatus next) {
        switch (status) {
            case NEW -> {
                return next == FilingSegmentStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == FilingSegmentStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(FilingSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "filing segment", code);
    }

    public double projectedLoad() {
        return Math.round((double) tenorDays * threshold * 100.0) / 100.0;
    }

    public FilingSegment copy() {
        return new FilingSegment(
                code,
                label,
                category,
                tenorDays,
                threshold,
                title,
                unit,
                approved,
                name,
                entityCode,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
