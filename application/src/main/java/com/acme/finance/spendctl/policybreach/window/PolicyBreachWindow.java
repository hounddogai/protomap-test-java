package com.acme.finance.spendctl.policybreach.window;

import com.acme.finance.kit.text.Text;

/** One policy breach window, with what the planners need to act on it. */
public final class PolicyBreachWindow {
    private final String code;
    private String title;
    private final double approvalLimit;
    private final int capacity;
    private String checksum;
    private String ownerId;
    private final String country;
    private final int sequence;
    private final double interestRate;
    private final String currency;
    private PolicyBreachWindowStatus status;

    public PolicyBreachWindow(
            String code,
            String title,
            double approvalLimit,
            int capacity,
            String checksum,
            String ownerId,
            String country,
            int sequence,
            double interestRate,
            String currency,
            PolicyBreachWindowStatus status) {
        this.code = code;
        this.title = title;
        this.approvalLimit = approvalLimit;
        this.capacity = capacity;
        this.checksum = checksum;
        this.ownerId = ownerId;
        this.country = country;
        this.sequence = sequence;
        this.interestRate = interestRate;
        this.currency = currency;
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

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getCountry() {
        return country;
    }

    public int getSequence() {
        return sequence;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getCurrency() {
        return currency;
    }

    public PolicyBreachWindowStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachWindowStatus status) {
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

    public boolean canMoveTo(PolicyBreachWindowStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PolicyBreachWindowStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                return next == PolicyBreachWindowStatus.REOPENED || next == PolicyBreachWindowStatus.ARCHIVED;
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
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedTotal() {
        return Math.round((interestRate - (double) capacity) * 100.0) / 100.0;
    }

    public PolicyBreachWindow copy() {
        return new PolicyBreachWindow(
                code,
                title,
                approvalLimit,
                capacity,
                checksum,
                ownerId,
                country,
                sequence,
                interestRate,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
