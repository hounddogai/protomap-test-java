package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.text.Text;

/** The record of a approval chain target and its current status. */
public final class ApprovalChainTarget {
    private String code;
    private String name;
    private final String summary;
    private int expiresAt;
    private String timezone;
    private int endsAt;
    private final int tenorDays;
    private final int bookingDate;
    private final double floorValue;
    private ApprovalChainTargetStatus status;

    public ApprovalChainTarget(
            String code,
            String name,
            String summary,
            int expiresAt,
            String timezone,
            int endsAt,
            int tenorDays,
            int bookingDate,
            double floorValue,
            ApprovalChainTargetStatus status) {
        this.code = code;
        this.name = name;
        this.summary = summary;
        this.expiresAt = expiresAt;
        this.timezone = timezone;
        this.endsAt = endsAt;
        this.tenorDays = tenorDays;
        this.bookingDate = bookingDate;
        this.floorValue = floorValue;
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

    public String getSummary() {
        return summary;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public ApprovalChainTargetStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainTargetStatus status) {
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

    public boolean canMoveTo(ApprovalChainTargetStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ApprovalChainTargetStatus.GRANTED || next == ApprovalChainTargetStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == ApprovalChainTargetStatus.REVOKED || next == ApprovalChainTargetStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == ApprovalChainTargetStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "approval chain target", code);
    }

    public double netVolume() {
        return Math.round((double) tenorDays * (double) bookingDate * 100.0) / 100.0;
    }

    public ApprovalChainTarget copy() {
        return new ApprovalChainTarget(
                code,
                name,
                summary,
                expiresAt,
                timezone,
                endsAt,
                tenorDays,
                bookingDate,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
