package com.acme.finance.revrec.schedule.schedulesummary;

import com.acme.finance.kit.text.Text;

/** A schedule mapping. Its code is unique within a tenant. */
public final class ScheduleMapping {
    private final String code;
    private final String title;
    private final String country;
    private final int windowDays;
    private final boolean approved;
    private final double principal;
    private final int priority;
    private ScheduleMappingStatus status;

    public ScheduleMapping(
            String code,
            String title,
            String country,
            int windowDays,
            boolean approved,
            double principal,
            int priority,
            ScheduleMappingStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.windowDays = windowDays;
        this.approved = approved;
        this.principal = principal;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCountry() {
        return country;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getPriority() {
        return priority;
    }

    public ScheduleMappingStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleMappingStatus status) {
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

    public boolean canMoveTo(ScheduleMappingStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ScheduleMappingStatus.RUNNING || next == ScheduleMappingStatus.DONE;
            }
            case RUNNING -> {
                return next == ScheduleMappingStatus.DONE;
            }
            case DONE -> {
                return next == ScheduleMappingStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ScheduleMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netLoad() {
        return Math.round(((double) windowDays + principal) * 100.0) / 100.0;
    }

    public ScheduleMapping copy() {
        return new ScheduleMapping(code, title, country, windowDays, approved, principal, priority, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
