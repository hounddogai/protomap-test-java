package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.text.Text;

/** A template segment as the template team keeps it. */
public final class TemplateSegment {
    private String code;
    private String name;
    private int revision;
    private String reviewer;
    private int capacity;
    private final boolean visible;
    private final int windowDays;
    private final double threshold;
    private final int tenorDays;
    private final double maximum;
    private TemplateSegmentStatus status;

    public TemplateSegment(
            String code,
            String name,
            int revision,
            String reviewer,
            int capacity,
            boolean visible,
            int windowDays,
            double threshold,
            int tenorDays,
            double maximum,
            TemplateSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.reviewer = reviewer;
        this.capacity = capacity;
        this.visible = visible;
        this.windowDays = windowDays;
        this.threshold = threshold;
        this.tenorDays = tenorDays;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getMaximum() {
        return maximum;
    }

    public TemplateSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TemplateSegmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == TemplateSegmentStatus.REJECTED || next == TemplateSegmentStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == TemplateSegmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(TemplateSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveTotal() {
        return Math.round(((double) tenorDays + maximum) * 100.0) / 100.0;
    }

    public TemplateSegment copy() {
        return new TemplateSegment(
                code,
                name,
                revision,
                reviewer,
                capacity,
                visible,
                windowDays,
                threshold,
                tenorDays,
                maximum,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
