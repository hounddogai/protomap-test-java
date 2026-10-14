package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.text.Text;

/** A contract exception as the contract team keeps it. */
public final class ContractException {
    private final String code;
    private final String name;
    private final int limit;
    private int endsAt;
    private final double cost;
    private ContractExceptionStatus status;

    public ContractException(
            String code,
            String name,
            int limit,
            int endsAt,
            double cost,
            ContractExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.limit = limit;
        this.endsAt = endsAt;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getLimit() {
        return limit;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getCost() {
        return cost;
    }

    public ContractExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(ContractExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ContractExceptionStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ContractExceptionStatus.SCHEDULED || next == ContractExceptionStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == ContractExceptionStatus.IN_PROGRESS || next == ContractExceptionStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == ContractExceptionStatus.COMPLETED || next == ContractExceptionStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ContractExceptionStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ContractExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round(((double) limit - (double) endsAt) * 100.0) / 100.0;
    }

    public ContractException copy() {
        return new ContractException(code, name, limit, endsAt, cost, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
