package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.text.Text;

/** A capped tax return checkpoint as the tax return team keeps it. */
public final class CappedTaxReturnCheckpoint {
    private final String code;
    private final String name;
    private final int tenorDays;
    private final double weight;
    private final int retries;
    private CappedTaxReturnCheckpointStatus status;

    public CappedTaxReturnCheckpoint(
            String code,
            String name,
            int tenorDays,
            double weight,
            int retries,
            CappedTaxReturnCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.weight = weight;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getWeight() {
        return weight;
    }

    public int getRetries() {
        return retries;
    }

    public CappedTaxReturnCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(CappedTaxReturnCheckpointStatus status) {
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

    public boolean canMoveTo(CappedTaxReturnCheckpointStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedTaxReturnCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped tax return checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedTotal() {
        return Math.round((weight - (double) tenorDays) * 100.0) / 100.0;
    }

    public CappedTaxReturnCheckpoint copy() {
        return new CappedTaxReturnCheckpoint(code, name, tenorDays, weight, retries, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
