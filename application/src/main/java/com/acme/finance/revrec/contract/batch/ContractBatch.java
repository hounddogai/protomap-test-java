package com.acme.finance.revrec.contract.batch;

import com.acme.finance.kit.text.Text;

/** The record of a contract batch and its current status. */
public final class ContractBatch {
    private final String code;
    private final String title;
    private final String category;
    private final boolean pinned;
    private final String country;
    private final String externalRef;
    private final String channel;
    private final String unit;
    private final double cost;
    private final boolean active;
    private final double ceiling;
    private ContractBatchStatus status;

    public ContractBatch(
            String code,
            String title,
            String category,
            boolean pinned,
            String country,
            String externalRef,
            String channel,
            String unit,
            double cost,
            boolean active,
            double ceiling,
            ContractBatchStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.pinned = pinned;
        this.country = country;
        this.externalRef = externalRef;
        this.channel = channel;
        this.unit = unit;
        this.cost = cost;
        this.active = active;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getCountry() {
        return country;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getChannel() {
        return channel;
    }

    public String getUnit() {
        return unit;
    }

    public double getCost() {
        return cost;
    }

    public boolean isActive() {
        return active;
    }

    public double getCeiling() {
        return ceiling;
    }

    public ContractBatchStatus getStatus() {
        return status;
    }

    public void setStatus(ContractBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ContractBatchStatus next) {
        switch (status) {
            case NEW -> {
                return next == ContractBatchStatus.RUNNING || next == ContractBatchStatus.FAILED;
            }
            case QUEUED -> {
                return next == ContractBatchStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ContractBatchStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ContractBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedExposure() {
        return Math.round(ceiling * cost * 100.0) / 100.0;
    }

    public ContractBatch copy() {
        return new ContractBatch(
                code,
                title,
                category,
                pinned,
                country,
                externalRef,
                channel,
                unit,
                cost,
                active,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
