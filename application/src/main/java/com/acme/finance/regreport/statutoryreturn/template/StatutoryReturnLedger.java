package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.text.Text;

/** A statutory return ledger as the statutory return team keeps it. */
public final class StatutoryReturnLedger {
    private String code;
    private String label;
    private double discount;
    private int endsAt;
    private final double cost;
    private final boolean active;
    private final int attempts;
    private final double rate;
    private StatutoryReturnLedgerStatus status;

    public StatutoryReturnLedger(
            String code,
            String label,
            double discount,
            int endsAt,
            double cost,
            boolean active,
            int attempts,
            double rate,
            StatutoryReturnLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.discount = discount;
        this.endsAt = endsAt;
        this.cost = cost;
        this.active = active;
        this.attempts = attempts;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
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

    public boolean isActive() {
        return active;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getRate() {
        return rate;
    }

    public StatutoryReturnLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnLedgerStatus status) {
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

    public boolean canMoveTo(StatutoryReturnLedgerStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == StatutoryReturnLedgerStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == StatutoryReturnLedgerStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round((double) attempts * discount * 100.0) / 100.0;
    }

    public StatutoryReturnLedger copy() {
        return new StatutoryReturnLedger(code, label, discount, endsAt, cost, active, attempts, rate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
