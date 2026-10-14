package com.acme.finance.fpna.scenario.audit;

import com.acme.finance.kit.text.Text;

/** A scenario audit as the scenario team keeps it. */
public final class ScenarioAudit {
    private String code;
    private String title;
    private final double floorValue;
    private final String reviewer;
    private int expiresAt;
    private int bookingDate;
    private ScenarioAuditStatus status;

    public ScenarioAudit(
            String code,
            String title,
            double floorValue,
            String reviewer,
            int expiresAt,
            int bookingDate,
            ScenarioAuditStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.reviewer = reviewer;
        this.expiresAt = expiresAt;
        this.bookingDate = bookingDate;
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

    public double getFloorValue() {
        return floorValue;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public ScenarioAuditStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioAuditStatus status) {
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

    public boolean canMoveTo(ScenarioAuditStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ScenarioAuditStatus.CLOSED;
            }
            case PENDING -> {
                return next == ScenarioAuditStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == ScenarioAuditStatus.SUSPENDED || next == ScenarioAuditStatus.CLOSED;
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

    public void moveTo(ScenarioAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedVolume() {
        return Math.round(((double) expiresAt + floorValue) * 100.0) / 100.0;
    }

    public ScenarioAudit copy() {
        return new ScenarioAudit(code, title, floorValue, reviewer, expiresAt, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
