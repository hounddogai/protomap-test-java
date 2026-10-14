package com.acme.finance.fpna.planversion.variance;

import com.acme.finance.kit.text.Text;

/** A plan version override as the plan version team keeps it. */
public final class PlanVersionOverride {
    private final String code;
    private final String label;
    private final String region;
    private final String counterparty;
    private final double interestRate;
    private final String externalRef;
    private PlanVersionOverrideStatus status;

    public PlanVersionOverride(
            String code,
            String label,
            String region,
            String counterparty,
            double interestRate,
            String externalRef,
            PlanVersionOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.region = region;
        this.counterparty = counterparty;
        this.interestRate = interestRate;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getRegion() {
        return region;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public PlanVersionOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionOverrideStatus status) {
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

    public boolean canMoveTo(PlanVersionOverrideStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PlanVersionOverrideStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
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

    public void moveTo(PlanVersionOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return interestRate;
    }

    public PlanVersionOverride copy() {
        return new PlanVersionOverride(code, label, region, counterparty, interestRate, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
