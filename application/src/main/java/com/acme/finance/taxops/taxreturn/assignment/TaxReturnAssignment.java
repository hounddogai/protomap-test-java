package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.text.Text;

/** A tax return assignment. Its code is unique within a tenant. */
public final class TaxReturnAssignment {
    private final String code;
    private final String name;
    private final double discount;
    private final String fiscalPeriod;
    private final double maximum;
    private final double cost;
    private final int retries;
    private final double ratio;
    private final String ownerId;
    private int expiresAt;
    private TaxReturnAssignmentStatus status;

    public TaxReturnAssignment(
            String code,
            String name,
            double discount,
            String fiscalPeriod,
            double maximum,
            double cost,
            int retries,
            double ratio,
            String ownerId,
            int expiresAt,
            TaxReturnAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.fiscalPeriod = fiscalPeriod;
        this.maximum = maximum;
        this.cost = cost;
        this.retries = retries;
        this.ratio = ratio;
        this.ownerId = ownerId;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getDiscount() {
        return discount;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getCost() {
        return cost;
    }

    public int getRetries() {
        return retries;
    }

    public double getRatio() {
        return ratio;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public TaxReturnAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnAssignmentStatus status) {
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

    public boolean canMoveTo(TaxReturnAssignmentStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == TaxReturnAssignmentStatus.PENDING || next == TaxReturnAssignmentStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == TaxReturnAssignmentStatus.SUSPENDED || next == TaxReturnAssignmentStatus.CLOSED;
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

    public void moveTo(TaxReturnAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "tax return assignment", code);
    }

    public double effectiveTotal() {
        return Math.round((cost - maximum) * 100.0) / 100.0;
    }

    public TaxReturnAssignment copy() {
        return new TaxReturnAssignment(
                code,
                name,
                discount,
                fiscalPeriod,
                maximum,
                cost,
                retries,
                ratio,
                ownerId,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
