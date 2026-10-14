package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.text.Text;

/** A policy breach ledger as the policy breach team keeps it. */
public final class PolicyBreachLedger {
    private final String code;
    private final String name;
    private final int bookingDate;
    private final String description;
    private final double score;
    private final double discount;
    private final boolean archived;
    private final double minimum;
    private final String ledgerCode;
    private PolicyBreachLedgerStatus status;

    public PolicyBreachLedger(
            String code,
            String name,
            int bookingDate,
            String description,
            double score,
            double discount,
            boolean archived,
            double minimum,
            String ledgerCode,
            PolicyBreachLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.description = description;
        this.score = score;
        this.discount = discount;
        this.archived = archived;
        this.minimum = minimum;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getDescription() {
        return description;
    }

    public double getScore() {
        return score;
    }

    public double getDiscount() {
        return discount;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public PolicyBreachLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PolicyBreachLedgerStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == PolicyBreachLedgerStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "policy breach ledger", code);
    }

    public double weightedExposure() {
        return Math.round(minimum * discount * 100.0) / 100.0;
    }

    public PolicyBreachLedger copy() {
        return new PolicyBreachLedger(
                code,
                name,
                bookingDate,
                description,
                score,
                discount,
                archived,
                minimum,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
