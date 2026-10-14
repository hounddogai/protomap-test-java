package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.kit.text.Text;

/** A provision exception as the provision team keeps it. */
public final class ProvisionException {
    private final String code;
    private final String label;
    private final String costCenter;
    private final double fxRate;
    private final double cost;
    private final int batchSize;
    private final double amount;
    private final double minimum;
    private final int capacity;
    private final String glAccount;
    private ProvisionExceptionStatus status;

    public ProvisionException(
            String code,
            String label,
            String costCenter,
            double fxRate,
            double cost,
            int batchSize,
            double amount,
            double minimum,
            int capacity,
            String glAccount,
            ProvisionExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.fxRate = fxRate;
        this.cost = cost;
        this.batchSize = batchSize;
        this.amount = amount;
        this.minimum = minimum;
        this.capacity = capacity;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getCost() {
        return cost;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getAmount() {
        return amount;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public ProvisionExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionExceptionStatus status) {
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

    public boolean canMoveTo(ProvisionExceptionStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ProvisionExceptionStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == ProvisionExceptionStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == ProvisionExceptionStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ProvisionExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedExposure() {
        return Math.round(((double) batchSize - fxRate) * 100.0) / 100.0;
    }

    public ProvisionException copy() {
        return new ProvisionException(
                code,
                label,
                costCenter,
                fxRate,
                cost,
                batchSize,
                amount,
                minimum,
                capacity,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
