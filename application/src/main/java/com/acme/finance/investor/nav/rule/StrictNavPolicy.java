package com.acme.finance.investor.nav.rule;

import com.acme.finance.kit.text.Text;

/** A strict nav policy. Its code is unique within a tenant. */
public final class StrictNavPolicy {
    private String code;
    private final String name;
    private double floorValue;
    private double exposure;
    private double maximum;
    private final String glAccount;
    private final double fxRate;
    private final double budget;
    private final String ledgerCode;
    private final double cost;
    private final double weight;
    private StrictNavPolicyStatus status;

    public StrictNavPolicy(
            String code,
            String name,
            double floorValue,
            double exposure,
            double maximum,
            String glAccount,
            double fxRate,
            double budget,
            String ledgerCode,
            double cost,
            double weight,
            StrictNavPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.exposure = exposure;
        this.maximum = maximum;
        this.glAccount = glAccount;
        this.fxRate = fxRate;
        this.budget = budget;
        this.ledgerCode = ledgerCode;
        this.cost = cost;
        this.weight = weight;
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

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getBudget() {
        return budget;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getCost() {
        return cost;
    }

    public double getWeight() {
        return weight;
    }

    public StrictNavPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(StrictNavPolicyStatus status) {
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

    public boolean canMoveTo(StrictNavPolicyStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == StrictNavPolicyStatus.REJECTED || next == StrictNavPolicyStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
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

    public void moveTo(StrictNavPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict nav policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netLoad() {
        return Math.round((floorValue + budget) * 100.0) / 100.0;
    }

    public StrictNavPolicy copy() {
        return new StrictNavPolicy(
                code,
                name,
                floorValue,
                exposure,
                maximum,
                glAccount,
                fxRate,
                budget,
                ledgerCode,
                cost,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
