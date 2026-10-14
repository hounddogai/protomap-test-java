package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.text.Text;

/** A commitment baseline. Its code is unique within a tenant. */
public final class CommitmentBaseline {
    private final String code;
    private final String title;
    private final int batchSize;
    private final int bookingDate;
    private final double budget;
    private final boolean approved;
    private final double interestRate;
    private final String glAccount;
    private final String description;
    private CommitmentBaselineStatus status;

    public CommitmentBaseline(
            String code,
            String title,
            int batchSize,
            int bookingDate,
            double budget,
            boolean approved,
            double interestRate,
            String glAccount,
            String description,
            CommitmentBaselineStatus status) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
        this.bookingDate = bookingDate;
        this.budget = budget;
        this.approved = approved;
        this.interestRate = interestRate;
        this.glAccount = glAccount;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getDescription() {
        return description;
    }

    public CommitmentBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CommitmentBaselineStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CommitmentBaselineStatus.VALIDATED || next == CommitmentBaselineStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == CommitmentBaselineStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedVolume() {
        return Math.round((budget + interestRate) * 100.0) / 100.0;
    }

    public CommitmentBaseline copy() {
        return new CommitmentBaseline(
                code,
                title,
                batchSize,
                bookingDate,
                budget,
                approved,
                interestRate,
                glAccount,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
