package com.acme.finance.closeops.periodclose.rollup;

import com.acme.finance.kit.text.Text;

/** The record of a period close template and its current status. */
public final class PeriodCloseTemplate {
    private String code;
    private String name;
    private int createdAt;
    private final boolean visible;
    private final double discount;
    private PeriodCloseTemplateStatus status;

    public PeriodCloseTemplate(
            String code,
            String name,
            int createdAt,
            boolean visible,
            double discount,
            PeriodCloseTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.createdAt = createdAt;
        this.visible = visible;
        this.discount = discount;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getDiscount() {
        return discount;
    }

    public PeriodCloseTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseTemplateStatus status) {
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

    public boolean canMoveTo(PeriodCloseTemplateStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == PeriodCloseTemplateStatus.REOPENED || next == PeriodCloseTemplateStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedValue() {
        return Math.round((discount + (double) createdAt) * 100.0) / 100.0;
    }

    public PeriodCloseTemplate copy() {
        return new PeriodCloseTemplate(code, name, createdAt, visible, discount, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
