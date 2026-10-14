package com.acme.finance.revrec.contract.contractagreement;

import com.acme.finance.kit.text.Text;

/** A contract metric as the contract team keeps it. */
public final class ContractMetric {
    private final String code;
    private final String label;
    private final String entityCode;
    private final String counterparty;
    private final int valueDate;
    private final String channel;
    private final double threshold;
    private final String glAccount;
    private final String description;
    private ContractMetricStatus status;

    public ContractMetric(
            String code,
            String label,
            String entityCode,
            String counterparty,
            int valueDate,
            String channel,
            double threshold,
            String glAccount,
            String description,
            ContractMetricStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.counterparty = counterparty;
        this.valueDate = valueDate;
        this.channel = channel;
        this.threshold = threshold;
        this.glAccount = glAccount;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getChannel() {
        return channel;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getDescription() {
        return description;
    }

    public ContractMetricStatus getStatus() {
        return status;
    }

    public void setStatus(ContractMetricStatus status) {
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

    public boolean canMoveTo(ContractMetricStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ContractMetricStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ContractMetricStatus.CANCELLED;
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

    public void moveTo(ContractMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedVolume() {
        return Math.round((double) valueDate * threshold * 100.0) / 100.0;
    }

    public ContractMetric copy() {
        return new ContractMetric(
                code,
                label,
                entityCode,
                counterparty,
                valueDate,
                channel,
                threshold,
                glAccount,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
