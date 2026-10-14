package com.acme.finance.cashmgmt.sweep.notice;

import com.acme.finance.kit.text.Text;

/** A sweep notice as the sweep team keeps it. */
public final class SweepNotice {
    private final String code;
    private final String label;
    private final double budget;
    private final double floorValue;
    private final boolean visible;
    private final String contactEmail;
    private SweepNoticeStatus status;

    public SweepNotice(
            String code,
            String label,
            double budget,
            double floorValue,
            boolean visible,
            String contactEmail,
            SweepNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.budget = budget;
        this.floorValue = floorValue;
        this.visible = visible;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getBudget() {
        return budget;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public SweepNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(SweepNoticeStatus status) {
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

    public boolean canMoveTo(SweepNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == SweepNoticeStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(SweepNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedLoad() {
        return Math.round((budget - floorValue) * 100.0) / 100.0;
    }

    public SweepNotice copy() {
        return new SweepNotice(code, label, budget, floorValue, visible, contactEmail, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
