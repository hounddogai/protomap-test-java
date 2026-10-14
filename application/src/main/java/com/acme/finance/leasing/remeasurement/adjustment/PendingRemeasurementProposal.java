package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.text.Text;

/** The record of a pending remeasurement proposal and its current status. */
public final class PendingRemeasurementProposal {
    private String code;
    private String title;
    private int createdAt;
    private final int expiresAt;
    private final double margin;
    private final int valueDate;
    private String timezone;
    private PendingRemeasurementProposalStatus status;

    public PendingRemeasurementProposal(
            String code,
            String title,
            int createdAt,
            int expiresAt,
            double margin,
            int valueDate,
            String timezone,
            PendingRemeasurementProposalStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
        this.margin = margin;
        this.valueDate = valueDate;
        this.timezone = timezone;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public double getMargin() {
        return margin;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public PendingRemeasurementProposalStatus getStatus() {
        return status;
    }

    public void setStatus(PendingRemeasurementProposalStatus status) {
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

    public boolean canMoveTo(PendingRemeasurementProposalStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == PendingRemeasurementProposalStatus.REJECTED || next == PendingRemeasurementProposalStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingRemeasurementProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending remeasurement proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "pending remeasurement proposal", code);
    }

    public double netLoad() {
        return Math.round((margin + (double) createdAt) * 100.0) / 100.0;
    }

    public PendingRemeasurementProposal copy() {
        return new PendingRemeasurementProposal(code, title, createdAt, expiresAt, margin, valueDate, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
