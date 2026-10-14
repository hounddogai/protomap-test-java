package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.text.Text;

/** One commitment proposal, with what the planners need to act on it. */
public final class CommitmentProposal {
    private String code;
    private String title;
    private final int priority;
    private final int bookingDate;
    private int valueDate;
    private int windowDays;
    private String entityCode;
    private String ownerId;
    private final double interestRate;
    private final double floorValue;
    private CommitmentProposalStatus status;

    public CommitmentProposal(
            String code,
            String title,
            int priority,
            int bookingDate,
            int valueDate,
            int windowDays,
            String entityCode,
            String ownerId,
            double interestRate,
            double floorValue,
            CommitmentProposalStatus status) {
        this.code = code;
        this.title = title;
        this.priority = priority;
        this.bookingDate = bookingDate;
        this.valueDate = valueDate;
        this.windowDays = windowDays;
        this.entityCode = entityCode;
        this.ownerId = ownerId;
        this.interestRate = interestRate;
        this.floorValue = floorValue;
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

    public int getPriority() {
        return priority;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public CommitmentProposalStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentProposalStatus status) {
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

    public boolean canMoveTo(CommitmentProposalStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CommitmentProposalStatus.REVOKED;
            }
            case GRANTED -> {
                return next == CommitmentProposalStatus.REVOKED || next == CommitmentProposalStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == CommitmentProposalStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedLoad() {
        return Math.round(floorValue * (double) valueDate * 100.0) / 100.0;
    }

    public CommitmentProposal copy() {
        return new CommitmentProposal(
                code,
                title,
                priority,
                bookingDate,
                valueDate,
                windowDays,
                entityCode,
                ownerId,
                interestRate,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
