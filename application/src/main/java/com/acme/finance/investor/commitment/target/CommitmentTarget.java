package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.text.Text;

/** The record of a commitment target and its current status. */
public final class CommitmentTarget {
    private final String code;
    private String title;
    private final double margin;
    private String ledgerCode;
    private final double floorValue;
    private String summary;
    private final String checksum;
    private final double rate;
    private final int bookingDate;
    private CommitmentTargetStatus status;

    public CommitmentTarget(
            String code,
            String title,
            double margin,
            String ledgerCode,
            double floorValue,
            String summary,
            String checksum,
            double rate,
            int bookingDate,
            CommitmentTargetStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.ledgerCode = ledgerCode;
        this.floorValue = floorValue;
        this.summary = summary;
        this.checksum = checksum;
        this.rate = rate;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getMargin() {
        return margin;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getRate() {
        return rate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public CommitmentTargetStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentTargetStatus status) {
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

    public boolean canMoveTo(CommitmentTargetStatus next) {
        switch (status) {
            case IDLE -> {
                return next == CommitmentTargetStatus.STOPPED;
            }
            case WARMING -> {
                return next == CommitmentTargetStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == CommitmentTargetStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netExposure() {
        return Math.round((rate + floorValue) * 100.0) / 100.0;
    }

    public CommitmentTarget copy() {
        return new CommitmentTarget(
                code,
                title,
                margin,
                ledgerCode,
                floorValue,
                summary,
                checksum,
                rate,
                bookingDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
