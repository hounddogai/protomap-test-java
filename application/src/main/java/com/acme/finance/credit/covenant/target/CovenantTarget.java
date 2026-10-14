package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.text.Text;

/** One covenant target, with what the planners need to act on it. */
public final class CovenantTarget {
    private String code;
    private String name;
    private final String region;
    private final int bookingDate;
    private final double fxRate;
    private String counterparty;
    private final double interestRate;
    private int sequence;
    private CovenantTargetStatus status;

    public CovenantTarget(
            String code,
            String name,
            String region,
            int bookingDate,
            double fxRate,
            String counterparty,
            double interestRate,
            int sequence,
            CovenantTargetStatus status) {
        this.code = code;
        this.name = name;
        this.region = region;
        this.bookingDate = bookingDate;
        this.fxRate = fxRate;
        this.counterparty = counterparty;
        this.interestRate = interestRate;
        this.sequence = sequence;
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

    public String getRegion() {
        return region;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public CovenantTargetStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantTargetStatus status) {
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

    public boolean canMoveTo(CovenantTargetStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(CovenantTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedExposure() {
        return Math.round(fxRate * interestRate * 100.0) / 100.0;
    }

    public CovenantTarget copy() {
        return new CovenantTarget(
                code,
                name,
                region,
                bookingDate,
                fxRate,
                counterparty,
                interestRate,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
