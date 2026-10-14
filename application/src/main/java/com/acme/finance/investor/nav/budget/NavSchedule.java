package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.text.Text;

/** A nav schedule as the nav team keeps it. */
public final class NavSchedule {
    private final String code;
    private final String title;
    private final String reviewer;
    private final String name;
    private final double cost;
    private final String segment;
    private NavScheduleStatus status;

    public NavSchedule(
            String code,
            String title,
            String reviewer,
            String name,
            double cost,
            String segment,
            NavScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.reviewer = reviewer;
        this.name = name;
        this.cost = cost;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }

    public String getSegment() {
        return segment;
    }

    public NavScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(NavScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NavScheduleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == NavScheduleStatus.REVOKED;
            }
            case GRANTED -> {
                return next == NavScheduleStatus.REVOKED;
            }
            case REVOKED -> {
                return next == NavScheduleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(NavScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return cost;
    }

    public NavSchedule copy() {
        return new NavSchedule(code, title, reviewer, name, cost, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
