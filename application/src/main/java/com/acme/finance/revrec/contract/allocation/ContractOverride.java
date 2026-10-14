package com.acme.finance.revrec.contract.allocation;

import com.acme.finance.kit.text.Text;

/** A contract override. Its code is unique within a tenant. */
public final class ContractOverride {
    private String code;
    private final String name;
    private int quantity;
    private double exposure;
    private final double minimum;
    private final double fxRate;
    private ContractOverrideStatus status;

    public ContractOverride(
            String code,
            String name,
            int quantity,
            double exposure,
            double minimum,
            double fxRate,
            ContractOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.exposure = exposure;
        this.minimum = minimum;
        this.fxRate = fxRate;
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

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getFxRate() {
        return fxRate;
    }

    public ContractOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(ContractOverrideStatus status) {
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

    public boolean canMoveTo(ContractOverrideStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ContractOverrideStatus.ARCHIVED;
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
                return next == ContractOverrideStatus.REOPENED || next == ContractOverrideStatus.ARCHIVED;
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

    public void moveTo(ContractOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "contract override", code);
    }

    public double netVolume() {
        return Math.round(fxRate * (double) quantity * 100.0) / 100.0;
    }

    public ContractOverride copy() {
        return new ContractOverride(code, name, quantity, exposure, minimum, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
