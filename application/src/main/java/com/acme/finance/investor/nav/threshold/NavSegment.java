package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.text.Text;

/** The record of a nav segment and its current status. */
public final class NavSegment {
    private final String code;
    private final String title;
    private int startsAt;
    private int limit;
    private final double approvalLimit;
    private final String counterparty;
    private int createdAt;
    private final boolean active;
    private String fiscalPeriod;
    private final int tenorDays;
    private final String source;
    private NavSegmentStatus status;

    public NavSegment(
            String code,
            String title,
            int startsAt,
            int limit,
            double approvalLimit,
            String counterparty,
            int createdAt,
            boolean active,
            String fiscalPeriod,
            int tenorDays,
            String source,
            NavSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.limit = limit;
        this.approvalLimit = approvalLimit;
        this.counterparty = counterparty;
        this.createdAt = createdAt;
        this.active = active;
        this.fiscalPeriod = fiscalPeriod;
        this.tenorDays = tenorDays;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isActive() {
        return active;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getSource() {
        return source;
    }

    public NavSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(NavSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NavSegmentStatus next) {
        switch (status) {
            case IDLE -> {
                return next == NavSegmentStatus.READY || next == NavSegmentStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == NavSegmentStatus.STOPPED;
            }
            case DRAINING -> {
                return next == NavSegmentStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(NavSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedExposure() {
        return Math.round(((double) createdAt - (double) limit) * 100.0) / 100.0;
    }

    public NavSegment copy() {
        return new NavSegment(
                code,
                title,
                startsAt,
                limit,
                approvalLimit,
                counterparty,
                createdAt,
                active,
                fiscalPeriod,
                tenorDays,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
