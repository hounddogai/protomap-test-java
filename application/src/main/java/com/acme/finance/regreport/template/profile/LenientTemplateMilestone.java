package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.text.Text;

/** One lenient template milestone, with what the planners need to act on it. */
public final class LenientTemplateMilestone {
    private final String code;
    private final String title;
    private final boolean visible;
    private int version;
    private int createdAt;
    private final int quantity;
    private final double ceiling;
    private LenientTemplateMilestoneStatus status;

    public LenientTemplateMilestone(
            String code,
            String title,
            boolean visible,
            int version,
            int createdAt,
            int quantity,
            double ceiling,
            LenientTemplateMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.visible = visible;
        this.version = version;
        this.createdAt = createdAt;
        this.quantity = quantity;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isVisible() {
        return visible;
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

    public int getQuantity() {
        return quantity;
    }

    public double getCeiling() {
        return ceiling;
    }

    public LenientTemplateMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(LenientTemplateMilestoneStatus status) {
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

    public boolean canMoveTo(LenientTemplateMilestoneStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == LenientTemplateMilestoneStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == LenientTemplateMilestoneStatus.CLOSED;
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

    public void moveTo(LenientTemplateMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient template milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveValue() {
        return Math.round(((double) createdAt + (double) version) * 100.0) / 100.0;
    }

    public LenientTemplateMilestone copy() {
        return new LenientTemplateMilestone(code, title, visible, version, createdAt, quantity, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
