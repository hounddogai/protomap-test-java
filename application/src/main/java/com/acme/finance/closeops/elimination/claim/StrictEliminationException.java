package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.text.Text;

/** One strict elimination exception, with what the planners need to act on it. */
public final class StrictEliminationException {
    private String code;
    private final String name;
    private final boolean approved;
    private String region;
    private final String checksum;
    private final double amount;
    private StrictEliminationExceptionStatus status;

    public StrictEliminationException(
            String code,
            String name,
            boolean approved,
            String region,
            String checksum,
            double amount,
            StrictEliminationExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.region = region;
        this.checksum = checksum;
        this.amount = amount;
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

    public boolean isApproved() {
        return approved;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getAmount() {
        return amount;
    }

    public StrictEliminationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(StrictEliminationExceptionStatus status) {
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

    public boolean canMoveTo(StrictEliminationExceptionStatus next) {
        switch (status) {
            case CREATED -> {
                return next == StrictEliminationExceptionStatus.VALIDATED || next == StrictEliminationExceptionStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == StrictEliminationExceptionStatus.PUBLISHED || next == StrictEliminationExceptionStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictEliminationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict elimination exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return amount;
    }

    public StrictEliminationException copy() {
        return new StrictEliminationException(code, name, approved, region, checksum, amount, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
