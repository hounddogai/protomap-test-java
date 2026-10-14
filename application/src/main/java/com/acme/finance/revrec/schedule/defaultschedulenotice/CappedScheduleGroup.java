package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.text.Text;

/** One capped schedule group, with what the planners need to act on it. */
public final class CappedScheduleGroup {
    private String code;
    private String title;
    private final double fxRate;
    private final boolean visible;
    private final boolean active;
    private CappedScheduleGroupStatus status;

    public CappedScheduleGroup(
            String code,
            String title,
            double fxRate,
            boolean visible,
            boolean active,
            CappedScheduleGroupStatus status) {
        this.code = code;
        this.title = title;
        this.fxRate = fxRate;
        this.visible = visible;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getFxRate() {
        return fxRate;
    }

    public boolean isVisible() {
        return visible;
    }

    public boolean isActive() {
        return active;
    }

    public CappedScheduleGroupStatus getStatus() {
        return status;
    }

    public void setStatus(CappedScheduleGroupStatus status) {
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

    public boolean canMoveTo(CappedScheduleGroupStatus next) {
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
                return next == CappedScheduleGroupStatus.REJECTED;
            }
            case REJECTED -> {
                return next == CappedScheduleGroupStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CappedScheduleGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped schedule group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "capped schedule group", code);
    }

    public double measuredValue() {
        return fxRate;
    }

    public CappedScheduleGroup copy() {
        return new CappedScheduleGroup(code, title, fxRate, visible, active, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
