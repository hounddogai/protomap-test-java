package com.acme.finance.credit.collateral.cycle;

import com.acme.finance.kit.text.Text;

/** A collateral rollup. Its code is unique within a tenant. */
public final class CollateralRollup {
    private final String code;
    private final String name;
    private final int attempts;
    private final String counterparty;
    private int version;
    private final double interestRate;
    private final String ownerId;
    private final double amount;
    private CollateralRollupStatus status;

    public CollateralRollup(
            String code,
            String name,
            int attempts,
            String counterparty,
            int version,
            double interestRate,
            String ownerId,
            double amount,
            CollateralRollupStatus status) {
        this.code = code;
        this.name = name;
        this.attempts = attempts;
        this.counterparty = counterparty;
        this.version = version;
        this.interestRate = interestRate;
        this.ownerId = ownerId;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getAmount() {
        return amount;
    }

    public CollateralRollupStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralRollupStatus status) {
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

    public boolean canMoveTo(CollateralRollupStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == CollateralRollupStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == CollateralRollupStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CollateralRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedTotal() {
        return Math.round(amount * (double) attempts * 100.0) / 100.0;
    }

    public CollateralRollup copy() {
        return new CollateralRollup(code, name, attempts, counterparty, version, interestRate, ownerId, amount, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
