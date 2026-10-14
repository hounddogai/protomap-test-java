package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.text.Text;

/** The record of a tiered pool agreement and its current status. */
public final class TieredPoolAgreement {
    private final String code;
    private String name;
    private String externalRef;
    private double threshold;
    private final String description;
    private final double amount;
    private final String counterparty;
    private double floorValue;
    private double ratio;
    private TieredPoolAgreementStatus status;

    public TieredPoolAgreement(
            String code,
            String name,
            String externalRef,
            double threshold,
            String description,
            double amount,
            String counterparty,
            double floorValue,
            double ratio,
            TieredPoolAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.externalRef = externalRef;
        this.threshold = threshold;
        this.description = description;
        this.amount = amount;
        this.counterparty = counterparty;
        this.floorValue = floorValue;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public TieredPoolAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(TieredPoolAgreementStatus status) {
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

    public boolean canMoveTo(TieredPoolAgreementStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredPoolAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered pool agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tiered pool agreement", code);
    }

    public double netValue() {
        return Math.round(amount * threshold * 100.0) / 100.0;
    }

    public TieredPoolAgreement copy() {
        return new TieredPoolAgreement(
                code,
                name,
                externalRef,
                threshold,
                description,
                amount,
                counterparty,
                floorValue,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
