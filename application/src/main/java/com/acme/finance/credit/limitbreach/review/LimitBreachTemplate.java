package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.text.Text;

/** One limit breach template, with what the planners need to act on it. */
public final class LimitBreachTemplate {
    private final String code;
    private String label;
    private double ceiling;
    private final int priority;
    private int version;
    private int createdAt;
    private final int windowDays;
    private final int graceDays;
    private final double fxRate;
    private final boolean archived;
    private LimitBreachTemplateStatus status;

    public LimitBreachTemplate(
            String code,
            String label,
            double ceiling,
            int priority,
            int version,
            int createdAt,
            int windowDays,
            int graceDays,
            double fxRate,
            boolean archived,
            LimitBreachTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.priority = priority;
        this.version = version;
        this.createdAt = createdAt;
        this.windowDays = windowDays;
        this.graceDays = graceDays;
        this.fxRate = fxRate;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getPriority() {
        return priority;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getFxRate() {
        return fxRate;
    }

    public boolean isArchived() {
        return archived;
    }

    public LimitBreachTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LimitBreachTemplateStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LimitBreachTemplateStatus.PENDING || next == LimitBreachTemplateStatus.ACTIVE;
            }
            case PENDING -> {
                return next == LimitBreachTemplateStatus.ACTIVE || next == LimitBreachTemplateStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == LimitBreachTemplateStatus.SUSPENDED || next == LimitBreachTemplateStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedTotal() {
        return Math.round(((double) windowDays - ceiling) * 100.0) / 100.0;
    }

    public LimitBreachTemplate copy() {
        return new LimitBreachTemplate(
                code,
                label,
                ceiling,
                priority,
                version,
                createdAt,
                windowDays,
                graceDays,
                fxRate,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
